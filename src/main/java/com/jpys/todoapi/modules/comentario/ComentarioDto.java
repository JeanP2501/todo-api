package com.jpys.todoapi.modules.comentario;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioDto {
	
	private Long id;
	private Long tareaId;
	private String comentario;
	private Boolean esActivo;
	
    private String creadoPor;
    private LocalDateTime fechaCreacion;
    private String modificadoPor;
    private LocalDateTime fechaModificacion;
    private String eliminadoPor;
    private LocalDateTime fechaEliminacion;


}
