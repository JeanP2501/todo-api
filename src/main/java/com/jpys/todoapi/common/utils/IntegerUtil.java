package com.jpys.todoapi.common.utils;

public final class IntegerUtil {
	
	private IntegerUtil() {}
	
	public static boolean esVacio(Integer numero) {
		if (numero == null) {
		    return true;
		} else if (numero < 1) {
			return true;
		}
		return false;
	}
	
    /**
     * Compara dos Integer y devuelve true si el primero es mayor.
     */
    public static boolean esMayorQue(Integer a, Integer b) {
        if (a == null || b == null) return false;
        return a > b;
    }
    
    /**
     * Retorna true si el Integer no es null y mayor que cero.
     */
    public static boolean esMayorACero(Integer valor) {
        return valor != null && valor > 0;
    }
    
    /**
     * Retorna true si el Integer no es null y menor o igual que cero.
     */
    public static boolean esMenorOIgualACero(Integer valor) {
        return valor != null && valor <= 0;
    }
    
    /**
     * Compara dos Integer de forma segura (null-safe).
     */
    public static boolean sonIguales(Integer a, Integer b) {
        return a != null && a.equals(b);
    }
    
    /**
     * Compara dos Integer y devuelve true si el primero es menor o igual.
     */
    public static boolean esMenorOIgualQue(Integer a, Integer b) {
        if (a == null || b == null) return false;
        return a <= b;
    }
    
	public static boolean esCero(Integer numero) {
		if (numero == null) return false;
		return numero == 0;
	}
	
	public static boolean esMenorQueCero(Integer numero) {
		if (numero == null) return true;
		return numero < 0;
	}

}
