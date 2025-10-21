package com.jpys.todoapi.modules.cargamasiva.enums;

public enum UploadStatus {
	
    PENDING("Pendiente de procesamiento"),
    PROCESSING("En proceso"),
    COMPLETED("Completado exitosamente"),
    COMPLETED_WITH_ERRORS("Completado con errores"),
    FAILED("Falló completamente"),
    CANCELLED("Cancelado por el usuario");
    
    private final String description;
    
    UploadStatus(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    public boolean isTerminal() {
        return this == COMPLETED || 
               this == COMPLETED_WITH_ERRORS || 
               this == FAILED || 
               this == CANCELLED;
    }

}
