package com.jpys.todoapi.modules.cargamasiva.service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.modules.cargamasiva.enums.UploadStatus;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;
import com.jpys.todoapi.modules.cargamasiva.model.entity.CargaMasiva;
import com.jpys.todoapi.modules.cargamasiva.model.entity.CargaMasivaError;
import com.jpys.todoapi.modules.cargamasiva.model.response.CargaMasivaEstadoResponse;
import com.jpys.todoapi.modules.cargamasiva.model.response.CargaMasivaResponse;
import com.jpys.todoapi.modules.cargamasiva.repository.CargaMasivaErrorRepository;
import com.jpys.todoapi.modules.cargamasiva.repository.CargaMasivaRepository;
import com.jpys.todoapi.modules.cargamasiva.service.processor.CargaMasivaProcessor;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CargaMasivaService {

	private final CargaMasivaRepository jobRepository;
    private final CargaMasivaErrorRepository errorRepository;
    private final Map<UploadType, CargaMasivaProcessor<?>> processors;
    @Value("${bulk-upload.batch-size:500}") private int batchSize;
    
    public CargaMasivaService(
    		CargaMasivaRepository jobRepository,
    		CargaMasivaErrorRepository errorRepository,
            List<CargaMasivaProcessor<?>> processorList) {
    	
        this.jobRepository = jobRepository;
        this.errorRepository = errorRepository;
        this.processors = processorList.stream()
        								.collect(Collectors.toMap(
						                	CargaMasivaProcessor::getType,
						                    Function.identity()
										));        
    }
    
    /**
     * PASO 1 y 2: Verifica el tipo, crea la carga y retorna 200 OK con el ID
     */
    public CargaMasivaResponse initiateUpload(
            MultipartFile file, 
            UploadType type, 
            Integer userId) {
        
        log.info("Iniciando carga masiva de tipo: {} por usuario: {}", type, userId);
        
        // Verificar que existe un procesador para este tipo
        if (!processors.containsKey(type)) {
            throw new IllegalArgumentException("No existe procesador para el tipo: " + type);
        }
        
        // Crear y guardar el job con estado inicial
        CargaMasiva job = new CargaMasiva();
        job.setTipoArchivo(type);
        job.setUploadUUID(UUID.randomUUID());
        job.setEstadoCarga(UploadStatus.PENDING);
        job.setTotalRegistros(0);
        job.setTotalProcesados(0);
        job.setCompletados(0);
        job.setFallidos(0);
        job.setFechaCreacion(LocalDateTime.now());
        job.setCreadoPor(userId);
        
        job = jobRepository.save(job);
        
        log.info("Carga masiva registrada con ID: {}", job.getId());
        
        try {
            byte[] fileContent = file.getBytes();
            String originalFilename = file.getOriginalFilename();
            
            // Pasar el byte array al método asíncrono
            processUploadAsync(fileContent, originalFilename, job.getId(), type);
            
        } catch (IOException e) {
            log.error("Error leyendo el archivo: {}", e.getMessage());
            job.setEstadoCarga(UploadStatus.FAILED);
            job.setErrorMessage("Error leyendo el archivo: " + e.getMessage());
            jobRepository.save(job);
            
            return CargaMasivaResponse.builder()
                    .id(job.getId())
                    .estadoCarga(UploadStatus.FAILED)
                    .message("Error al leer el archivo: " + e.getMessage())
                    .build();
        }
        
        log.info("Retornando respuesta inmediata al usuario - El procesamiento continúa en background");
        
        // Retornar 200 OK con el ID del proceso
        return CargaMasivaResponse.builder()
                .id(job.getId())
                .estadoCarga(UploadStatus.PENDING)
                .message("Carga masiva iniciada correctamente. ID del proceso: " + job.getId())
                .build();
    }
    
    /**
     * PASO 3: Procesa la carga de forma asíncrona
     */
    @Async("bulkUploadExecutor")
    public void processUploadAsync(byte[] fileContent, String originalFilename, Integer jobId, UploadType type) {
        log.info("Iniciando procesamiento asíncrono - JobId: {}", jobId);
        
        CargaMasiva job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job no encontrado"));
        
        List<CargaMasivaError> errorList = new ArrayList<>();
        
        try {
            // Cambiar estado a PROCESSING
            job.setEstadoCarga(UploadStatus.PROCESSING);
            job.setFechaIniciado(LocalDateTime.now());
            jobRepository.save(job);
            
            // Obtener el procesador
            CargaMasivaProcessor processor = processors.get(type);
            
            // Parsear el archivo
            List<?> records = processor.parseFile(fileContent, originalFilename);
            job.setTotalProcesados(records.size());
            jobRepository.save(job);
            
            log.info("Total de registros a procesar: {}", records.size());
            
            // Decidir si usar batch o procesamiento individual
            if (processor.supportsBatchProcessing() && records.size() > 10) {
                log.info("Usando procesamiento en LOTES (más rápido)");
                processRecordsWithBatch(records, processor, job, errorList);
            } else {
                log.info("Usando procesamiento INDIVIDUAL");
                processRecordsIndividually(records, processor, job, errorList);
            }
            
            // PASO 4: Cambiar estado a FINALIZADO
            job.setEstadoCarga(UploadStatus.COMPLETED);
            job.setFechaTerminado(LocalDateTime.now());
            jobRepository.save(job);
            
            log.info("Carga masiva FINALIZADA - JobId: {}, Éxitos: {}, Fallos: {}", 
                    jobId, job.getCompletados(), job.getFallidos());
            
        } catch (Exception e) {
            log.error("Error crítico procesando carga masiva: {}", e.getMessage(), e);
            job.setEstadoCarga(UploadStatus.FAILED);
            job.setErrorMessage(e.getMessage());
            job.setFechaTerminado(LocalDateTime.now());
            jobRepository.save(job);
        } finally {
            // Insertar todos los errores acumulados en batch
            if (!errorList.isEmpty()) {
                log.info("Insertando {} errores en base de datos", errorList.size());
                errorRepository.saveAll(errorList);
            }
        }
    }
    
    /**
     * NUEVO: Procesamiento en LOTES (BATCH) - MUY RÁPIDO
     * Acumula entidades válidas y las inserta en grupos
     */
    private <T> void processRecordsWithBatch(
            List<T> records, 
            CargaMasivaProcessor<T> processor, 
            CargaMasiva job,
            List<CargaMasivaError> errorList) {
    	
    	try {
    		log.info("=============DELAY 15 SEG=============");
			TimeUnit.SECONDS.sleep(15);
			log.info("=============FIN DEL DELAY=============");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        List<Object> currentBatch = new ArrayList<>();
        int rowNumber = 1;
        int totalBatches = 0;
        
        for (T record : records) {
            try {
                // Validar el registro
                processor.validateRecord(record, rowNumber);
                
                // Preparar la entidad (sin guardar aún)
                Object entity = processor.prepareEntity(record, job.getId());
                currentBatch.add(entity);
                
                // Cuando el batch alcanza el tamaño límite, insertar todo de una vez
                if (currentBatch.size() >= batchSize) {
                    processor.saveBatch(new ArrayList<>(currentBatch));
                    job.setCompletados(job.getCompletados() + currentBatch.size());
                    totalBatches++;
                    
                    log.debug("Batch #{} insertado: {} registros", totalBatches, currentBatch.size());
                    currentBatch.clear();
                }
                
            } catch (Exception e) {
                log.debug("Error en fila {}: {}", rowNumber, e.getMessage());
                
                CargaMasivaError error = new CargaMasivaError();
                error.setCargaMasivaId(job.getId());
                error.setFilaNro(rowNumber);
                error.setErrorMessage(e.getMessage());
                error.setFilaData(record.toString().length() > 500 
                        ? record.toString().substring(0, 500) 
                        : record.toString());
                error.setFechaCreacion(LocalDateTime.now());
                
                errorList.add(error);
                job.setFallidos(job.getFallidos() + 1);
            }
            
            job.setTotalProcesados(job.getTotalProcesados() + 1);
            
            // Guardar progreso cada 100 registros
            if (rowNumber % 100 == 0) {
                jobRepository.save(job);
                log.info("Progreso: {}/{} registros procesados ({} batches completados)", 
                        job.getTotalProcesados(), job.getTotalRegistros(), totalBatches);
            }
            
            rowNumber++;
        }
        
        // Insertar el último batch si tiene registros
        if (!currentBatch.isEmpty()) {
            try {
                processor.saveBatch(new ArrayList<>(currentBatch));
                job.setCompletados(job.getCompletados() + currentBatch.size());
                totalBatches++;
                log.info("Último batch insertado: {} registros", currentBatch.size());
            } catch (Exception e) {
                log.error("Error insertando último batch: {}", e.getMessage());
                // Marcar todos como fallidos
                job.setFallidos(job.getFallidos() + currentBatch.size());
                job.setCompletados(job.getCompletados() - currentBatch.size());
            }
        }
        
        jobRepository.save(job);
        log.info("Procesamiento por lotes completado: {} batches totales", totalBatches);
    }
    
    /**
     * Procesa los registros uno por uno
     */
    private <T> void processRecordsIndividually(
            List<T> records, 
            CargaMasivaProcessor<T> processor, 
            CargaMasiva job,
            List<CargaMasivaError> errorList) {
        
        int rowNumber = 1;
        
        for (T record : records) {
            try {
                // Validar el registro
                processor.validateRecord(record, rowNumber);
                
                // Insertar el registro
                processor.processRecord(record, job.getId());
                
                // Incrementar contador de éxitos
                job.setCompletados(job.getCompletados() + 1);
                
            } catch (Exception e) {
                // Si falla, agregar a la lista de errores
                log.debug("Error en fila {}: {}", rowNumber, e.getMessage());
                
                CargaMasivaError error = new CargaMasivaError();
                error.setCargaMasivaId(job.getId());
                error.setFilaNro(rowNumber);
                error.setErrorMessage(e.getMessage());
                error.setFilaData(record.toString().length() > 500 
                        ? record.toString().substring(0, 500) 
                        : record.toString());
                error.setFechaCreacion(LocalDateTime.now());
                
                errorList.add(error);
                
                // Incrementar contador de fallos
                job.setFallidos(job.getFallidos() + 1);
            }
            
            // Actualizar contador de procesados
            job.setCompletados(job.getCompletados() + 1);
            
            // Guardar progreso cada 100 registros
            if (rowNumber % 100 == 0) {
                jobRepository.save(job);
                log.info("Progreso: {}/{} registros procesados", 
                        job.getCompletados(), job.getTotalRegistros());
            }
            
            rowNumber++;
        }
        
        // Guardar el estado final
        jobRepository.save(job);
    }
    
    /**
     * Consultar el estado de un job
     */
    public CargaMasivaEstadoResponse getJobStatus(Integer jobId) {
    	CargaMasiva job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job no encontrado"));
        
        double progress = job.getTotalRegistros() > 0 
                ? (job.getTotalProcesados() * 100.0) / job.getTotalRegistros() 
                : 0.0;
        
        List<CargaMasivaError> errors = errorRepository.findByCargaMasivaId(jobId);
        
        List<CargaMasivaEstadoResponse.ErrorDetalle> errorDetails = errors.stream()
                .map(e -> CargaMasivaEstadoResponse.ErrorDetalle.builder()
                        .filaNro(e.getFilaNro())
                        .errorMessage(e.getErrorMessage())
                        .filaData(e.getFilaData())
                        .build())
                .collect(Collectors.toList());
        
        return CargaMasivaEstadoResponse.builder()
                .id(job.getId())
                .tipoArchivo(job.getTipoArchivo())
                .estadoCarga(job.getEstadoCarga())
                .totalRegistros(job.getTotalRegistros())
                .totalProcesados(job.getTotalProcesados())
                .completados(job.getCompletados())
                .fallidos(job.getFallidos())
                .porcentaProgreso(Math.round(progress * 100.0) / 100.0)
                .fechaCreacion(job.getFechaCreacion())
                .fechaIniciado(job.getFechaIniciado())
                .fechaTerminado(job.getFechaTerminado())
                .errorMessage(job.getErrorMessage())
                .errores(errorDetails)
                .build();
    }
    
    /**
     * Obtener todos los jobs de un usuario
     */
    public List<CargaMasivaEstadoResponse> getUserJobs(Integer userId) {
        return jobRepository.findByCreadoPorOrderByFechaCreacionDesc(userId)
                .stream()
                .map(job -> getJobStatus(job.getId()))
                .collect(Collectors.toList());
    }

}
