package com.jpys.todoapi.modules.cargamasiva.enums;

import java.util.Arrays;

public enum ProcessingMode {
	
	SYNC("Procesamiento síncrono - espera respuesta"),
    ASYNC("Procesamiento asíncrono - respuesta inmediata con ID de seguimiento");
    
    private final String description;
    
    ProcessingMode(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
    
    public static ProcessingMode fromString(String value) {
        if (value == null) {
            return ASYNC; // valor por defecto
        }
        
        try {
            return ProcessingMode.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                String.format("ProcessingMode inválido: '%s'. Valores válidos: %s", 
                    value, Arrays.toString(ProcessingMode.values())));
        }
    }
    
}
