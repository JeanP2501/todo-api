package com.jpys.todoapi.modules.tarea;

import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.common.validation.anotations.ValidEnum;
import com.jpys.todoapi.common.validation.anotations.ValidFile;
import com.jpys.todoapi.modules.cargamasiva.enums.ProcessingMode;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TareaMasivoRequest {
	
    @NotNull(message = "El archivo es requerido")
    @ValidFile(
        extensions = {"csv", "xlsx", "xls"}, 
        maxSize = 10485760, // 10MB
        message = "El archivo debe ser CSV o Excel y no exceder 10MB"
    )
    private MultipartFile file;
    
    @NotNull(message = "El tipo de carga es requerido")
    private UploadType uploadType;
    
    @ValidEnum(
        enumClass = ProcessingMode.class, 
        message = "El modo de procesamiento debe ser SYNC o ASYNC",
        allowNull = true
    )
    private String processingMode = "ASYNC";
    
    private Map<String, String> metadata;
    
    // Método helper para obtener el enum
    public ProcessingMode getProcessingModeEnum() {
        return processingMode != null ? 
            ProcessingMode.fromString(processingMode) : 
            ProcessingMode.ASYNC;
    }

}
