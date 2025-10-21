package com.jpys.todoapi.common.utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashUtil {
	
	public static String generarHashPersona(String documento, String correo, String celular) {
		String normalizado = (documento == null ? "" : documento.trim()) + "|" +
                			 (correo == null ? "" : correo.trim().toLowerCase()) + "|" +
                			 (celular == null ? "" : StringUtil.normalizarCelular(celular));
		
		return generarHashIdentificador(normalizado);
	}
	
	public static String generarHashLead(Integer embudoId, Integer personaId, String valorUnico, String periodo) {
	    String periodoValido = (periodo == null) ? "" : periodo.trim();
	    String valorUnicoValido = (valorUnico == null) ? "" : valorUnico.trim();
	    
	    String base = embudoId + "|" + 
	    			  personaId + "|" + 
	    			  valorUnicoValido + "|" +
	    			  periodoValido;

	    return generarHashIdentificador(base);
	}

    public static String generarHashIdentificador(String textoNormalizado) {
        try {
            String normalizado = textoNormalizado;

            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(normalizado.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                hexString.append(String.format("%02x", b));
            }

            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error generando hash para identificador de tabla", e);
        }
    }
    
}
