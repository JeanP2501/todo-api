package com.jpys.todoapi.modules.tarea;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TareaEstado {
	
    PENDIENTE("PENDIENTE"),
    EN_PROGRESO("EN_PROGRESO"),
    COMPLETADO("COMPLETADO"),
    CANCELADO("CANCELADO");
    
    private final String value;
    
    TareaEstado(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    @JsonValue
    public String toValue() {
        return this.value;
    }
    
    @JsonCreator
    public static TareaEstado fromValue(String value) {
        for (TareaEstado status : TareaEstado.values()) {
            if (status.value.equals(value)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Invalid TaskStatus: " + value);
    }
    
}
