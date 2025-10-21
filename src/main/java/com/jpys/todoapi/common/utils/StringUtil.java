package com.jpys.todoapi.common.utils;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.text.Normalizer;
import java.util.Base64;
import java.util.Locale;

public final class StringUtil {
	
	private StringUtil() {}
	
	public static Boolean existeEnLista(String[] lista, String elementoBuscar) {
		if (esVacio(elementoBuscar))
			return Boolean.FALSE;
		for (int i = 0; i < lista.length; i++) {
			String elemento = lista[i];
			if (elemento.equals(elementoBuscar))
				return Boolean.TRUE;
		}
		return Boolean.FALSE;
	}
	
    public static String formatearDecimales(double value) {        
        return String.format(Locale.US, "%1$,.2f", value);
    }	
	
    
    public static String obtenerValorCadenaSinNulo(String variable) {
		if (variable == null || variable.length() == 0)
			return "";
		return variable;
	}

	public static String obtenerExtension(String nombreArchivo) {
	    if (nombreArchivo == null || nombreArchivo.isEmpty()) {
	        return "";
	    }
	    int indicePunto = nombreArchivo.lastIndexOf('.');
	    if (indicePunto == -1) {
	        return "";
	    }
	    return nombreArchivo.substring(indicePunto + 1);
	}
	
	public static boolean esVacio(String texto) {
		if(texto == null)
			return true;
		return texto.isBlank();
	}
	
	public static String nombreAleatorio( int cantCaracteres) {
        SecureRandom random = new SecureRandom();
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder nombreAleatorio = new StringBuilder(cantCaracteres);
        for (int i = 0; i < cantCaracteres; i++) {
            int indice = random.nextInt(caracteres.length());
            char caracterAleatorio = caracteres.charAt(indice);
            nombreAleatorio.append(caracterAleatorio);
        }
        String nombre = nombreAleatorio.toString();        
        return nombre;
	}

	/**
	 * 
	 * @return true si el texto tiene solo numeros enteros
	 */
	public static boolean esNumerico(String string) {	
	    return string != null && string.matches("\\d+");
	}
	
    /**
     * Normaliza el número de celular eliminando espacios, guiones,
     * paréntesis y manteniendo solo los dígitos.
     * 
     * @param celular Número ingresado por el usuario
     * @return Número normalizado (solo dígitos)
     */
    public static String normalizarCelular(String celular) {
        if (!esVacio(celular)) {
        	return celular.replaceAll("[^\\d]", "");
        }
        return celular;
    }
    
    public static void normalizarCelularV(String celular) {
    	if (StringUtil.esVacio(celular)) {
    		normalizarCelular(celular);
        }
    }
    
    /**
     * Normaliza un nombre o apellido: elimina espacios duplicados,
     * aplica capitalización tipo "Juan Pérez" y opcionalmente quita acentos.
     */
    public static String normalizarNombre(String input, boolean quitarAcentos) {
    	if (!esVacio(input)) {	
	        // Quitar espacios innecesarios
	        String limpio = input.trim().replaceAll("\\s+", " ").toLowerCase();
	
	        // Quitar acentos si es necesario
	        if (quitarAcentos) {
	            limpio = Normalizer.normalize(limpio, Normalizer.Form.NFD)
	                               .replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
	        }
	
	        // Capitalizar cada palabra
	        String[] palabras = limpio.split(" ");
	        StringBuilder resultado = new StringBuilder();
	
	        for (String palabra : palabras) {
	            if (palabra.length() > 0) {
	                resultado.append(Character.toUpperCase(palabra.charAt(0)))
	                         .append(palabra.substring(1))
	                         .append(" ");
	            }
	        }
	
	        return resultado.toString().trim();
    	}    	
    	return input;
    }
    
    public static void normalizarNombreV(String input, boolean quitarAcentos) {
    	if(StringUtil.esVacio(input)) {
    		normalizarNombre(input, quitarAcentos);
    	}
    }
    
    public static String capitalizeFirstLetterSafe(String input) {
        if (!esVacio(input)) {	
	        char firstChar = input.charAt(0);
	        String rest = input.substring(1);
	
	        if (Character.isLetter(firstChar)) {
	            return Character.toUpperCase(firstChar) + rest.toLowerCase();
	        }
        }
        return input;
    }
    
    //---Base64 To String
    public static String decodeBytesToString(String b64) {
    	byte[] decodedBytes = Base64.getDecoder().decode(b64);
    	return new String(decodedBytes, StandardCharsets.UTF_8);
    }
    
  //---String to Base 64
    public static String encodeStringToBase64(String input) {
        if (input == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(input.getBytes(StandardCharsets.UTF_8));
    }
}
