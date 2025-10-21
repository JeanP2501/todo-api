package com.jpys.todoapi.modules.cargamasiva.service.processor;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.common.exception.ValidationException;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;
import com.jpys.todoapi.modules.tarea.Tarea;
import com.jpys.todoapi.modules.tarea.TareaDto;
import com.jpys.todoapi.modules.tarea.TareaEstado;
import com.jpys.todoapi.modules.tarea.TareaPrioridad;
import com.jpys.todoapi.modules.tarea.TareaRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class TareaCargaMasivaProcessor implements CargaMasivaProcessor<TareaDto> {
	
	// TODO: Inyecta tu repositorio real de usuarios
    @Autowired private TareaRepository tareaRepository;
    
    @Override
    public UploadType getType() {
        return UploadType.TAREAS;
    }
    
    @Override
    public boolean supportsBatchProcessing() {
        return true; // Sí soporta batch processing
    }
    
    @Override
    public List<TareaDto> parseFile(MultipartFile file) throws Exception {
        List<TareaDto> users = new ArrayList<>();
        
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            
            String line;
            boolean isFirstLine = true;
            
            while ((line = reader.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }
                
                String[] fields = line.split(";"); // controlar para comas normal
                
                if (fields.length >= 2) { // 2 indica la cantidad de datos (SIEMPRE MODIFICAR)
                	TareaDto user = TareaDto.builder()
                			.titulo(fields[0].trim())
                            .descripcion(fields[1].trim())
                            .prioridad(fields[2].trim())                            
                            .build();
                    users.add(user);
                }
            }
        }
        
        log.info("Archivo parseado: {} usuarios encontrados", users.size());
        return users;
    }
    
    @Override
    public void validateRecord(TareaDto record, int rowNumber) throws ValidationException {
        if (record.getDescripcion() == null || record.getDescripcion().trim().isEmpty()) {
            throw new ValidationException("El nombre es obligatorio");
        }
        
        if (record.getPrioridad() == null || record.getPrioridad().trim().isEmpty()) {
            throw new ValidationException("La prioridad es obligatorio");
        }
    }
    
    @Override
    @Transactional
    public void processRecord(TareaDto record, Integer jobId) throws Exception {
        // Este método se usa cuando NO se hace batch processing
        // Lo mantenemos por compatibilidad
        
        // TODO: Implementar guardado individual
        /*
        User user = new User();
        user.setName(record.getName());
        user.setEmail(record.getEmail());
        user.setPhone(record.getPhone());
        user.setRole(record.getRole());
        user.setCreatedAt(LocalDateTime.now());
        user.setBulkUploadJobId(jobId);
        
        userRepository.save(user);
        */
        
        log.debug("Usuario procesado individualmente: {}", record.getDescripcion());
    }
    
    // ========== NUEVOS MÉTODOS PARA BATCH PROCESSING ==========
    
    @Override
    public Object prepareEntity(TareaDto record, Integer jobId) throws Exception {
        // Preparar la entidad User sin guardarla aún
        
        // TODO: Reemplazar con tu entidad User real
        
    	Tarea user = new Tarea();
        user.setDescripcion(record.getDescripcion());
        user.setTitulo(record.getTitulo());
        user.setEstado(TareaEstado.PENDIENTE);
        user.setPrioridad(TareaPrioridad.fromValue(record.getPrioridad()));
        user.setFechaVencimiento(LocalDateTime.now());
        user.setFechaCreacion(LocalDateTime.now());
        user.setEsActivo(true);
        
        // TEMPORAL: Retornar el DTO (REEMPLAZAR EN PRODUCCIÓN)
        return user;
    }
    
    @Override
    @Transactional
    public void saveBatch(List<?> entities) throws Exception {
        // Guardar todas las entidades de una sola vez
        
        // TODO: Implementar guardado en lote real
        
        List<Tarea> users = entities.stream()
                .map(e -> (Tarea) e)
                .collect(Collectors.toList());
        
        tareaRepository.saveAll(users);
        
        log.debug("Batch de {} usuarios guardado exitosamente", users.size());
        
        
        // TEMPORAL: Solo log (REEMPLAZAR EN PRODUCCIÓN)
        log.debug("Batch de {} usuarios preparado (implementar saveBatch)", entities.size());
    }

}
