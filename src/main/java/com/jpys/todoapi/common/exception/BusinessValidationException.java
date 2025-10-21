package com.jpys.todoapi.common.exception;

import java.util.Collections;
import java.util.List;

import com.jpys.todoapi.common.exception.response.DetailResponse;

public class BusinessValidationException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	private final List<DetailResponse> validationErrors;
    
    public BusinessValidationException(List<DetailResponse> validationErrors) {
        super("Errores de validación de negocio");
        this.validationErrors = validationErrors;
    }
    
    public BusinessValidationException(String field, String message) {
        this(Collections.singletonList(
            DetailResponse.builder()
                .field(field)
                .message(message)
                .build()
        ));
    }
    
    public List<DetailResponse> getValidationErrors() {
        return validationErrors;
    }

}
