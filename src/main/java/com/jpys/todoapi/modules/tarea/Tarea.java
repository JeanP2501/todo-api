package com.jpys.todoapi.modules.tarea;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.jpys.todoapi.core.auditoria.AuditableEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TAREAS")
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Tarea extends AuditableEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "TITULO", nullable = false, length = 200)
    private String titulo;
    
    @Column(name = "DESCRIPCION", columnDefinition = "nvarchar(max)")
    private String descripcion;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADO", nullable = false, length = 20)    
    private TareaEstado estado = TareaEstado.PENDIENTE;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "PRIORIDAD", nullable = false, length = 20)    
    private TareaPrioridad prioridad = TareaPrioridad.MEDIO;
    
    @Column(name = "FECHAVENCIMIENTO")
    private LocalDateTime fechaVencimiento;
    
    @Column(name = "FECHACOMPLETADO")
    private LocalDateTime fechaCompletado;
    
    @Column(name = "ESACTIVO")
    private Boolean esActivo = true;
    
    @Column(name = "PARENTID")
    private Long parentId;
    
    @Column(name = "ORDEN")
    private Integer orden;
    
    @Column(name = "FECHAINICIO")
    private LocalDateTime fechaInicio;
    
    @Column(name = "HORASESTIMADAS", precision = 5, scale = 2)
    private BigDecimal horasEstimadas;
    
    @Column(name = "HORASACTUALES", precision = 5, scale = 2)    
    private BigDecimal horasActuales = BigDecimal.ZERO;
    
    @Column(name = "ELIMINADOPOR", length = 100)
    private String eliminadoPor;
    
    @Column(name = "FECHAELIMINACION")
    private LocalDateTime fechaEliminacion;

    // Métodos de negocio
    public void completar() {
        this.estado = TareaEstado.COMPLETADO;
        this.fechaCompletado = LocalDateTime.now();
    }

    public void iniciar() {
        if (this.estado == TareaEstado.PENDIENTE) {
            this.estado = TareaEstado.EN_PROGRESO;
            this.fechaInicio = LocalDateTime.now();
        }
    }

    public boolean estaVencida() {
        return fechaVencimiento != null && 
               LocalDateTime.now().isAfter(fechaVencimiento) && 
               estado != TareaEstado.COMPLETADO;
    }

}
