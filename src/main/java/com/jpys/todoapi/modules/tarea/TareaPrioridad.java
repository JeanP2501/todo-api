package com.jpys.todoapi.modules.tarea;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TareaPrioridad {
	
  	BAJO("BAJO"),
    MEDIO("MEDIO"),
    ALTO("ALTO"),
    URGENTE("URGENTE");
    
    private final String value;
    
    TareaPrioridad(String value) {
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
    public static TareaPrioridad fromValue(String value) {
        for (TareaPrioridad priority : TareaPrioridad.values()) {
            if (priority.value.equals(value)) {
                return priority;
            }
        }
        throw new IllegalArgumentException("Invalid TareaPrioridad: " + value);
    }
}
