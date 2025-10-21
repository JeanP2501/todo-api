package com.jpys.todoapi.common.exception.handler;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jpys.todoapi.common.exception.BusinessValidationException;
import com.jpys.todoapi.common.exception.ResourceNotFoundException;
import com.jpys.todoapi.common.exception.ValidationException;
import com.jpys.todoapi.common.exception.constants.Constantes;
import com.jpys.todoapi.common.exception.response.DetailResponse;
import com.jpys.todoapi.common.exception.response.ErrorResponse;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handlerGenericException(Exception exception, HttpServletRequest request){
		ErrorResponse error = ErrorResponse.builder()
				.serverMessage(exception.getLocalizedMessage())
				.url(request.getRequestURL().toString())
				.method(request.getMethod())
				.timestamp(LocalDateTime.now())
				.message("Error interno en el servidor.")
				.severity(Constantes.DANGER)
				.status(HttpStatus.INTERNAL_SERVER_ERROR.value())
				.build();
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	}
	
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {
        
        List<DetailResponse> validationMessages = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(error -> DetailResponse.builder()
                .field(error.getField())
                .message(error.getDefaultMessage())
                .rejectedValue(error.getRejectedValue())
                .build())
            .distinct()
            .sorted(Comparator.comparing(DetailResponse::getField))
            .collect(Collectors.toList());
        
        ErrorResponse response = ErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .url(request.getRequestURL().toString())
            .method(request.getMethod())
            .status(HttpStatus.BAD_REQUEST.value())
            .severity("W")
            .message("Errores de validación en los datos de entrada")
            .validationMessages(validationMessages)
            .build();
        
        return ResponseEntity.badRequest().body(response);
    }
	
	@ExceptionHandler(ValidationException.class)
	public ResponseEntity<?> handlerValidationException(ValidationException exception, HttpServletRequest request){        
		ErrorResponse error = ErrorResponse.builder()
				.serverMessage(exception.getLocalizedMessage())
				.url(request.getRequestURL().toString())
				.method(request.getMethod())
				.timestamp(LocalDateTime.now())
				.message("Error de validación.")
//				.listMessage(exception.getErrors())
				.severity(Constantes.WARNING)
				.build();        
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<?> handlerResourceNotFoundException(ResourceNotFoundException exception, HttpServletRequest request){		
		ErrorResponse error = ErrorResponse.builder()
				.serverMessage(exception.getLocalizedMessage())
				.url(request.getRequestURL().toString())
				.method(request.getMethod())
				.timestamp(LocalDateTime.now())
				.message("Recurso no encontrado.")
//				.listMessage(exception.getErrors())
				.severity(Constantes.WARNING)
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(IOException.class)
	public ResponseEntity<?> handlerIOException(IOException exception, HttpServletRequest request){
		ErrorResponse error = ErrorResponse.builder()
				.serverMessage(exception.getLocalizedMessage())
				.url(request.getRequestURL().toString())
				.method(request.getMethod())
				.timestamp(LocalDateTime.now())
				.message("No se ha podido leer/escribir el archivo.")				
				.severity(Constantes.DANGER)
				.build();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	}
	
	@ExceptionHandler(NullPointerException.class)
	public ResponseEntity<?> handlerNullPointerException(NullPointerException exception, HttpServletRequest request){		
		ErrorResponse error = ErrorResponse.builder()
				.serverMessage(exception.getLocalizedMessage())
				.url(request.getRequestURL().toString())
				.method(request.getMethod())
				.timestamp(LocalDateTime.now())
				.message("Error de objeto vacío.")				
				.severity(Constantes.DANGER)
				.build();
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<?> handlerDataIntegrityException(DataIntegrityViolationException exception, HttpServletRequest request){
		ErrorResponse error = new ErrorResponse();
		error.setServerMessage(exception.getLocalizedMessage());
		error.setUrl(request.getRequestURL().toString());
		error.setMethod(request.getMethod());
		
		String globalMessage = "Violación de las reglas de integridad de datos. Por favor, verifique la información enviada.";

		String causeMessage = exception.getMostSpecificCause().getMessage();
		if (causeMessage != null) {
		    if (causeMessage.toLowerCase().contains("unique") || causeMessage.toLowerCase().contains("duplicate")) {
		        globalMessage = "Ya existe un registro con estos datos. Verifique duplicados.";
		    } else if (causeMessage.toLowerCase().contains("foreign key")) {
		        globalMessage = "La información está relacionada con otros registros y no se puede completar la operación.";
		    } else if (causeMessage.toLowerCase().contains("not null")) {
		        globalMessage = "Faltan datos obligatorios. Verifique que todos los campos requeridos estén completos.";
		    }
		}

		error.setMessage(globalMessage);        
		error.setTimestamp(LocalDateTime.now());
        error.setSeverity(Constantes.DANGER);
		return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	}
	
	@ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<ErrorResponse> handleBusinessValidationException(
            BusinessValidationException ex,
            HttpServletRequest request) {

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now())
            .url(request.getRequestURI())
            .method(request.getMethod())
            .status(HttpStatus.UNPROCESSABLE_ENTITY.value())
            .severity(Constantes.WARNING)
            .message("Errores de validación de reglas de negocio")
            .validationMessages(ex.getValidationErrors())
            .build();
        
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(errorResponse);
    }
	
}
