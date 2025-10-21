package com.jpys.todoapi.modules.cargamasiva.enums;

public enum UploadType {
	
    TAREAS("Tareas"),
    COMENTARIOS("Comentarios");
    
    private final String description;
    
    UploadType(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }

}
