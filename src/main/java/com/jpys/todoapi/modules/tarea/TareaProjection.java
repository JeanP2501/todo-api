package com.jpys.todoapi.modules.tarea;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface TareaProjection {
    Long getId();
    String getTitulo();
    String getDescripcion();
    String getEstado();
    String getPrioridad();
    LocalDateTime getFechaVencimiento();
    LocalDateTime getFechaCompletado();
    LocalDateTime getFechaCreacion();
    LocalDateTime getFechaModificacion();
    String getCreadoPor();
    String getModificadoPor();
    Boolean getEsActivo();
    Long getParentId();
    Integer getOrden();
    LocalDateTime getFechaInicio();
    BigDecimal getHorasEstimadas();
    BigDecimal getHorasActuales();
}
