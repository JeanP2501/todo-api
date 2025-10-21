package com.jpys.todoapi.common.exception;

import java.util.ArrayList;
import java.util.List;

public class ResourceNotFoundException  extends RuntimeException {

	private static final long serialVersionUID = 1L;
	
	private List<String> errors;
	
	public ResourceNotFoundException(List<String> errors) {
		this.errors = errors;
	}
	
	public ResourceNotFoundException(String mensaje) {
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