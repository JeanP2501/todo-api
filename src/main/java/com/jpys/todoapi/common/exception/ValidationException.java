package com.jpys.todoapi.common.exception;

import java.util.ArrayList;
import java.util.List;

public class ValidationException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;
	
	private List<String> errors;
	
	public ValidationException(List<String> errors) {
		this.errors = errors;
	}
	
	public ValidationException(String mensaje) {
		this.errors = new ArrayList<>();
		this.errors.add(mensaje);
	}

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}

}
