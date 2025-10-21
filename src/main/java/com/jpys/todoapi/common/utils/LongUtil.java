package com.jpys.todoapi.common.utils;

public final class LongUtil {
	
	private LongUtil() {}
	
    public static boolean esNulo(Long valor) {
        return valor == null;
    }

    /**
     * Retorna true si el Long es null o igual a cero.
     */
    public static boolean esNuloOCero(Long valor) {
        return valor == null || valor == 0L;
    }

    /**
     * Retorna true si el Long es null o menor que cero.
     */
    public static boolean esVacio(Long valor) {
        return valor == null || valor < 1L;
    }

    /**
     * Retorna true si el Long no es null y mayor que cero.
     */
    public static boolean esMayorACero(Long valor) {
        return valor != null && valor > 0L;
    }
    
    /**
     * Retorna true si el Long no es null y es menor o igual que cero.
     */
    public static boolean esMenorOIgualACero(Long valor) {
        return valor != null && valor <= 0L;
    }

    /**
     * Convierte null a 0L.
     */
    public static long valorOCero(Long valor) {
        return valor != null ? valor : 0L;
    }

    /**
     * Compara dos Longs de forma segura.
     */
    public static boolean sonIguales(Long a, Long b) {
        return a != null && a.equals(b);
    }

    /**
     * Compara dos Longs y devuelve true si el primero es mayor.
     */
    public static boolean esMayorQue(Long a, Long b) {
        if (a == null || b == null) return false;
        return a > b;
    }

    /**
     * Compara dos Longs y devuelve true si el primero es menor o igual.
     */
    public static boolean esMenorOIgualQue(Long a, Long b) {
        if (a == null || b == null) return false;
        return a <= b;
    }

}
