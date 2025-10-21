package com.jpys.todoapi.modules.cargamasiva.model.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CARGAMASIVAERRORES")
public class CargaMasivaError {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "CARGAMASIVAID", nullable = false)
	private Integer cargaMasivaId;

    @Column(name = "FILANRO")
    private Integer filaNro;

    @Column(name = "ERRORMESSAGE", columnDefinition = "NVARCHAR(MAX)")
    private String errorMessage;

    @Column(name = "FILADATA", columnDefinition = "NVARCHAR(MAX)")
    private String filaData;

    @Column(name = "FECHACREACION")
    private LocalDateTime fechaCreacion;

}
