package com.jpys.todoapi.common.utils;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public final class ListaUtil {
	
	private ListaUtil() {}

    /**
     * Retorna true si la lista es null o está vacía.
     */
    public static boolean esVacio(Collection<?> lista) {
        return lista == null || lista.isEmpty();
    }

    /**
     * Retorna true si la lista contiene elementos.
     */
    public static boolean noEsVacia(Collection<?> lista) {
        return !esVacio(lista);
    }

    /**
     * Retorna el primer elemento de la lista (null-safe).
     */
    public static <T> T obtenerPrimero(List<T> lista) {
        if (esVacio(lista)) return null;
        return lista.get(0);
    }

    /**
     * Retorna el último elemento de la lista (null-safe).
     */
    public static <T> T obtenerUltimo(List<T> lista) {
        if (esVacio(lista)) return null;
        return lista.get(lista.size() - 1);
    }

    /**
     * Elimina elementos nulos de una lista.
     */
    public static <T> List<T> limpiarNulos(List<T> lista) {
        if (esVacio(lista)) return List.of();
        return lista.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    /**
     * Devuelve una lista con los elementos distintos (sin duplicados).
     */
    public static <T> List<T> eliminarDuplicados(List<T> lista) {
        if (esVacio(lista)) return List.of();
        return lista.stream().distinct().collect(Collectors.toList());
    }

    /**
     * Devuelve true si una lista contiene al menos un valor no nulo.
     */
    public static <T> boolean contieneAlMenosUnElemento(List<T> lista) {
        return lista != null && lista.stream().anyMatch(Objects::nonNull);
    }

}
