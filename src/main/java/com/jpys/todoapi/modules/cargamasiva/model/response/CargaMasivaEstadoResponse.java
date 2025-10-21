package com.jpys.todoapi.modules.cargamasiva.model.response;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import com.jpys.todoapi.modules.cargamasiva.enums.ProcessingMode;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadStatus;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CargaMasivaEstadoResponse {
	
	private Integer id;
	private UUID uploadUUID;
	private String nombreArchivo;
	private UploadType tipoArchivo;
    private UploadStatus estadoCarga;
    private Integer totalRegistros;
    private Integer totalProcesados;
    private Integer completados;
    private Integer fallidos;
    private String errorMessage;
    private LocalDateTime fechaIniciado;
    private LocalDateTime fechaTerminado;
    private ProcessingMode modoProcesamiento;
    private Integer creadoPor;
    private LocalDateTime fechaCreacion;
    private Integer modificadoPor;
    private LocalDateTime fechaModificacion;
    private Double porcentaProgreso;
    private List<ErrorDetalle> errores;
    
    @Data
    @Builder
    public static class ErrorDetalle {
        private Integer filaNro;
        private String errorMessage;
        private String filaData;
    }

}
