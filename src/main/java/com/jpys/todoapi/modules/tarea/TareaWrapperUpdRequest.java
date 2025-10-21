package com.jpys.todoapi.modules.tarea;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TareaWrapperUpdRequest {
	
	private Long id;
	
	@JsonInclude(JsonInclude.Include.NON_NULL)
	private TareaUpdRequest header;
	

}
