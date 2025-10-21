package com.jpys.todoapi.modules.comentario;

import com.jpys.todoapi.core.auditoria.AuditableEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "comentarios")
@Data
@EqualsAndHashCode(callSuper = true)
@AllArgsConstructor
@NoArgsConstructor
public class Comentario extends AuditableEntity {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
	@Column(name = "tareaId")
    private Long tareaId;
	
    @Column(name = "comentario", columnDefinition = "nvarchar(max)")
    private String comentario;
	
    @Column(name = "esActivo")
    private Boolean esActivo = true;

}
