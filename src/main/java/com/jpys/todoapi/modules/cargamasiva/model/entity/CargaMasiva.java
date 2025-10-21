package com.jpys.todoapi.modules.cargamasiva.model.entity;

import java.time.LocalDateTime;
import java.util.UUID;

import com.jpys.todoapi.modules.cargamasiva.enums.ProcessingMode;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadStatus;
import com.jpys.todoapi.modules.cargamasiva.enums.UploadType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CARGASMASIVAS")
public class CargaMasiva {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "UPLOADUUID", nullable = false, unique = true)    
    private UUID uploadUUID;

    @Column(name = "NOMBREARCHIVO", length = 100)
    private String nombreArchivo;

    @Enumerated(EnumType.STRING)
    @Column(name = "TIPOARCHIVO", length = 50)
    private UploadType tipoArchivo;

    @Enumerated(EnumType.STRING)
    @Column(name = "ESTADOCARGA", length = 30)
    private UploadStatus estadoCarga;

    @Column(name = "TOTALREGISTROS")
    private Integer totalRegistros;

    @Column(name = "TOTALPROCESADOS")
    private Integer totalProcesados;

    @Column(name = "COMPLETADOS")
    private Integer completados;

    @Column(name = "FALLIDOS")
    private Integer fallidos;

    @Column(name = "ERRORMESSAGE", columnDefinition = "NVARCHAR(MAX)")
    private String errorMessage;

    @Column(name = "FECHAINICIADO")
    private LocalDateTime fechaIniciado;

    @Column(name = "FECHATERMINADO")
    private LocalDateTime fechaTerminado;

    @Enumerated(EnumType.STRING)
    @Column(name = "MODOPROCESAMIENTO", length = 20)
    private ProcessingMode modoProcesamiento;

    @Column(name = "CREADOPOR")
    private Integer creadoPor;

    @Column(name = "FECHACREACION")
    private LocalDateTime fechaCreacion;

    @Column(name = "MODIFICADOPOR")
    private Integer modificadoPor;

    @Column(name = "FECHAMODIFICACION")
    private LocalDateTime fechaModificacion;
    
}
