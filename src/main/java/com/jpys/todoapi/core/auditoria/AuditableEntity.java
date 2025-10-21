package com.jpys.todoapi.core.auditoria;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
@Data
public abstract class AuditableEntity {
	
    @CreatedDate
    @Column(name = "fechaCreacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;
    
    @LastModifiedDate
    @Column(name = "fechaModificacion")
    private LocalDateTime fechaModificacion;
    
    @CreatedBy
    @Column(name = "creadoPor", length = 100, updatable = false)
    private String creadoPor;
    
    @LastModifiedBy
    @Column(name = "modificadoPor", length = 100)
    private String modificadoPor;
    
    @Column(name = "eliminadoPor", length = 100, updatable = false)
    private String eliminadoPor;
    
    @Column(name = "fechaEliminacion")
    private LocalDateTime fechaEliminacion;

}
