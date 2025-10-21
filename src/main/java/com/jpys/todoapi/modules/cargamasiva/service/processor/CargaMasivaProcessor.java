package com.jpys.todoapi.modules.cargamasiva.service.processor;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.common.exception.ValidationException;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;

public interface CargaMasivaProcessor<T> {
	
	/**
     * Retorna el tipo de carga que maneja este procesador
     */
    UploadType getType();
    
    /**
     * Parsea el archivo y retorna una lista de DTOs
     */
    List<T> parseFile(MultipartFile file) throws Exception;
    
    /**
     * NUEVO: Parsea el archivo desde un byte array
     * Este método se usa para procesamiento asíncrono real
     */
    default List<T> parseFile(byte[] fileContent, String originalFilename) throws Exception {
        // Implementación por defecto que convierte byte[] a MultipartFile temporal
        // Los procesadores pueden sobrescribir este método para optimización
        return parseFile(new InMemoryMultipartFile(fileContent, originalFilename));
    }
    
    /**
     * Valida un registro individual
     */
    void validateRecord(T record, int rowNumber) throws ValidationException;
    
    /**
     * Procesa y guarda un registro individual en la base de datos
     * Este método se usa cuando NO se usa batch processing
     */
    void processRecord(T record, Integer jobId) throws Exception;
    
    // ========== METODOS PARA BATCH PROCESSING ==========
    
    /**
     * Prepara una entidad a partir del DTO sin guardarla en BD
     * Se usa para acumular entidades antes de hacer batch insert
     */
    Object prepareEntity(T record, Integer jobId) throws Exception;
    
    /**
     * Guarda un lote de entidades de una sola vez (batch insert)
     * Esto es mucho más rápido que guardar una por una
     */
    void saveBatch(List<?> entities) throws Exception;
    
    /**
     * Indica si este procesador soporta batch processing
     * Por defecto retorna true. Si no quieres usar batch, retorna false
     */
    default boolean supportsBatchProcessing() {
        return true;
    }

}
