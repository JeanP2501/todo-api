package com.jpys.todoapi.modules.tarea;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import com.jpys.todoapi.modules.comentario.ComentarioCrearRequest;

import jakarta.validation.Valid;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TareaCrearRequest {
	
	@NotBlank(message = "El título no puede estar vacío")
	@Size(min = 1, max = 100, message = "Entre 1 y 100 caracteres")
	private String titulo;
	
    private String descripcion;
    
    @NotBlank(message = "El estado no puede estar vacío")
    @Size(min = 1, max = 20, message = "Entre 1 y 20 caracteres")
    private String estado;
    
    @NotBlank(message = "La prioridad no puede estar vacío")
    @Size(min = 1, max = 20, message = "Entre 1 y 20 caracteres")
    private String prioridad;
    
    @FutureOrPresent(message = "La fecha de vencimiento no puede ser pasada")
    private LocalDateTime fechaVencimiento;
    
    @FutureOrPresent(message = "La fecha completado debe ser hoy en adelante")
    private LocalDateTime fechaCompletado;
    
    @FutureOrPresent(message = "La fecha de inicio debe ser hoy en adelante")
    private LocalDateTime fechaInicio;
    
    @Positive(message = "Las horas estimadas deben ser mayor a 0")
    private BigDecimal horasEstimadas;
    
    @Positive(message = "Las horas actuales deben ser mayor a 0")
    private BigDecimal horasActuales;
    
    private Long parentId;
    
    private Integer orden;
    
    @Valid
    private List<ComentarioCrearRequest> comentarios;
    
}
