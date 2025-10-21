package com.jpys.todoapi.common.utils;

import java.util.regex.Pattern;

public class RegexUtil {
	
	private RegexUtil() {}
	
    /**
     * Verifica si el texto cumple con el patrón dado.
     *
     * @param valor   El texto a validar.
     * @param patron  El patrón regex (por ejemplo "A|I|O").
     * @return true si cumple, false si no.
     */
    public static boolean cumplePatron(String valor, String patron) {
        if (valor == null || patron == null) {
            return false;
        }
        return Pattern.matches(patron, valor);
    }

}
