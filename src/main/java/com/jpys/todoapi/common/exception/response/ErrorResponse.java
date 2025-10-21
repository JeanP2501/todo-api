package com.jpys.todoapi.common.exception.response;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	@JsonFormat(pattern="yyyy/MM/dd HH:mm:ss")
	private LocalDateTime timestamp;
	
	private String url;
	
	private String method;
	
	int status;
	
	/* MENSAJES DE ERROR */
	
	private String severity;
	
	private String message;
	
	private List<DetailResponse> validationMessages;
	
	private String serverMessage;

}
