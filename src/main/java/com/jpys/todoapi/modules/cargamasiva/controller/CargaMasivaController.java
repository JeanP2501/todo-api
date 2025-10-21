package com.jpys.todoapi.modules.cargamasiva.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;
import com.jpys.todoapi.modules.cargamasiva.model.response.CargaMasivaEstadoResponse;
import com.jpys.todoapi.modules.cargamasiva.model.response.CargaMasivaResponse;
import com.jpys.todoapi.modules.cargamasiva.service.CargaMasivaService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/v1/carga-masiva")
@RequiredArgsConstructor
@Slf4j
public class CargaMasivaController {
	
	private final CargaMasivaService bulkUploadService;
    
    /**
     * Endpoint para iniciar carga masiva
     * Retorna 200 OK con mensaje e ID del proceso
     */
    @PostMapping("/upload")
    public ResponseEntity<CargaMasivaResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("type") UploadType type,
            @RequestParam("userId") Integer userId) {
        
        log.info("Recibiendo solicitud de carga masiva - Tipo: {}, Usuario: {}", type, userId);
        
        // Validaciones básicas
        if (file.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body(CargaMasivaResponse.builder()
                            .message("El archivo está vacío")
                            .build());
        }
        
        String filename = file.getOriginalFilename();
        if (filename == null || !filename.endsWith(".csv")) {
            return ResponseEntity.badRequest()
                    .body(CargaMasivaResponse.builder()
                            .message("Solo se aceptan archivos CSV")
                            .build());
        }
        
        try {
            // Iniciar la carga (esto registra y dispara el proceso asíncrono)
        	CargaMasivaResponse response = bulkUploadService.initiateUpload(file, type, userId);
            
            // Retornar 200 OK con el ID del proceso
            return ResponseEntity.ok(response);
            
        } catch (IllegalArgumentException e) {
            log.error("Tipo de carga no válido", e);
            return ResponseEntity.badRequest()
                    .body(CargaMasivaResponse.builder()
                            .message(e.getMessage())
                            .build());
        } catch (Exception e) {
            log.error("Error iniciando carga masiva", e);
            return ResponseEntity.internalServerError()
                    .body(CargaMasivaResponse.builder()
                            .message("Error al iniciar la carga: " + e.getMessage())
                            .build());
        }
    }
    
    /**
     * Consultar el estado de un proceso de carga
     */
    @GetMapping("/status/{jobId}")
    public ResponseEntity<CargaMasivaEstadoResponse> getJobStatus(@PathVariable Integer jobId) {
        try {
        	CargaMasivaEstadoResponse response = bulkUploadService.getJobStatus(jobId);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Obtener todos los procesos de carga de un usuario
     */
    @GetMapping("/my-jobs")
    public ResponseEntity<List<CargaMasivaEstadoResponse>> getMyJobs(
            @RequestHeader("X-User-Id") Integer userId) {
        List<CargaMasivaEstadoResponse> jobs = bulkUploadService.getUserJobs(userId);
        return ResponseEntity.ok(jobs);
    }
    
    /**
     * Obtener solo los errores de un proceso
     */
    @GetMapping("/status/{jobId}/errors")
    public ResponseEntity<List<CargaMasivaEstadoResponse.ErrorDetalle>> getJobErrors(
            @PathVariable Integer jobId) {
        try {
        	CargaMasivaEstadoResponse response = bulkUploadService.getJobStatus(jobId);
            return ResponseEntity.ok(response.getErrores());
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

}
