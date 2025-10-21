package com.jpys.todoapi.common.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.jpys.todoapi.common.exception.ValidationException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;


public final class GeneralUtil {
	
	private GeneralUtil() {}
	
	public static String hash(String HashCorreo) {
		String correoMinuscula = HashCorreo.toLowerCase();
		String respuesta = correoMinuscula.substring(0, correoMinuscula.indexOf("@")-4).replaceAll("[a-z]", "*")
		+ HashCorreo.substring(HashCorreo.indexOf("@")-4,HashCorreo.length());
		return respuesta;
	}

	public static List<String> mensaje(List<String> listMessage, String mensaje) {		
		listMessage.add(mensaje);
		return listMessage;		
	}
	
	public static <T> void ejecutarValidacionesRequest(String cabeceraTexto, T dto) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();
        Set<ConstraintViolation<T>> violaciones = validator.validate(dto);

        if (!violaciones.isEmpty()) {            
            List<String> mensajes = new ArrayList<>();            
            if(!cabeceraTexto.isBlank())
            	mensajes.add(cabeceraTexto);            
            for (ConstraintViolation<T> violacion : violaciones) {                
                mensajes.add(violacion.getMessage());
            }
            throw new ValidationException(mensajes);
        }
    }
	
    public static <T extends Comparable<T>> int compareDates(T date1, T date2) {
        if (date1 == null && date2 == null) {
            return 0; // Ambas fechas son nulas, consideradas iguales
        }
        if (date1 == null) {
            return -1; // Si la primera es nula, es menor
        }
        if (date2 == null) {
            return 1; // Si la segunda es nula, es mayor
        }
        return date1.compareTo(date2); // Comparación natural de fechas
    }
    
    public static String concatenarNombres(String nombre, String apPaterno, String apMaterno) {
    	return apPaterno.trim() + " " + apMaterno.trim() + ", " + nombre.trim();
    }
	
}
