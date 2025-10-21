package com.jpys.todoapi.common.utils;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class BooleanUtil {
	
	private BooleanUtil () {}
	
	public static boolean esNull(Boolean valor) {
		return valor == null;
	}
	
	public static boolean esNull(Integer numero) {
		return numero == null;		
	}
	
	 /**
     * Devuelve true si el valor es igual a Boolean.TRUE
     */
    public static boolean esTrue(Boolean valor) {
        return Boolean.TRUE.equals(valor);
    }

    /**
     * Devuelve true si el valor es igual a Boolean.FALSE
     */
    public static boolean esFalse(Boolean valor) {
        return Boolean.FALSE.equals(valor);
    }

    /**
     * Convierte un String a Boolean. Acepta "1", "true", "yes", "y" como true.
     */
    public static boolean desdeString(String valor) {
        if (valor == null) return false;
        switch (valor.trim().toLowerCase()) {
            case "1":
            case "true":
            case "yes":
            case "y":
                return true;
            default:
                return false;
        }
    }

    /**
     * Convierte booleano a int (1 para true, 0 para false)
     */
    public static int aEntero(Boolean valor) {
        return esTrue(valor) ? 1 : 0;
    }

    /**
     * Convierte booleano a String "A" o "I" (ejemplo de Activo/Inactivo)
     */
    public static String aFlagAI(Boolean valor) {
        return esTrue(valor) ? "A" : "I";
    }
    
    /**
     * Validar si un string es número 
     */
	public static boolean esNumeric(String str){
		boolean isNumeric =  str.matches("[+-]?\\d*(\\.\\d+)?");
		if(isNumeric){
			return true;
		}else{
			return false;
		}
	}
	
	/**
	 * Validar si un string cumple el formato de correo
	 */
	public static boolean esCorreoValido(String srt) {
		boolean valido = false;
		Pattern pat = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");
		Matcher mat = pat.matcher(srt);
		valido = mat.find();
		return valido;
	}
	
	/**
	 * Validar si existe al menos un elemento más en la lista
	 */
	public static <T> boolean existeUnElementoMas(List<T> lista, int indice) {
		return ((indice + 1) < lista.size());
	}
	
	
	public static boolean esSoloNumero(String texto) {
	    return texto.matches("[0-9]+");
	}
	
	public static boolean cumpleLongitudMaxima(String valor, int max) {
		return valor.length() <= max;		
	}

	public static boolean cumpleValorMinimo(Integer valor, int min) {
	    return valor >= min;
	}

	public static boolean cumpleValorMaximo(Integer valor, int max) {
	    return valor <= max;
	}

}
