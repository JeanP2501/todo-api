package com.jpys.todoapi.modules.tarea;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TareaResponse {
	
    private Long id;
    private String titulo;
    private String descripcion;
    private String estado;
    private String prioridad;
    private LocalDateTime fechaVencimiento;
    private LocalDateTime fechaCompletado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    private String creadoPor;
    private String modificadoPor;
    private Boolean esActivo;
    private Long parentId;
    private Integer orden;
    private LocalDateTime fechaInicio;
    private BigDecimal horasEstimadas;
    private BigDecimal horasActuales;

}
