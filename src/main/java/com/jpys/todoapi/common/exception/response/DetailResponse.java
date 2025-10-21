package com.jpys.todoapi.common.exception.response;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class DetailResponse implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Integer lineNumber;
	private String field;
	private String message;
	private Object rejectedValue;
	
}
