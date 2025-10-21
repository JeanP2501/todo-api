package com.jpys.todoapi.modules.comentario;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComentarioCrearRequest {

	private Long tareaId;
	
	@NotBlank(message = "El comentario no puede estar vacío")
	private String comentario;
	
}
