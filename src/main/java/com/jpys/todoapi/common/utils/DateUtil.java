package com.jpys.todoapi.common.utils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import com.jpys.todoapi.common.exception.ValidationException;



public final class DateUtil {
	
	private DateUtil() {}
	
    // --- FORMATOS ---
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	
	public static <T extends Comparable<T>> boolean fechaEsMenor(T fch, T fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");
        int comparison = fch.compareTo(fchComparar);
        if (comparison < 0) {
            return true;
        }
        return false;
    }
	
	public static <T extends Comparable<T>> boolean fechaEsMayor(T fch, T fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");

        int comparison = fch.compareTo(fchComparar);
        if (comparison > 0) {
            return true;
        }
        return false;
    }
	
	public static <T extends Comparable<T>> boolean fechaEsIgual(T fch, T fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");
        int comparison = fch.compareTo(fchComparar);
        if (comparison == 0) {
            return true;
        }
        return false;
    }
	
    // --- VALIDACIONES ---
    public static boolean esFechaPasada(LocalDate fecha) {
        return fecha != null && fecha.isBefore(LocalDate.now());
    }
    
    public static boolean esFechaPasada(LocalDateTime fecha, LocalDateTime fecha2) {
        return fecha != null && fecha.isBefore(fecha2);
    }

    public static boolean esHoy(LocalDate fecha) {
        return fecha != null && fecha.isEqual(LocalDate.now());
    }

    public static boolean esFutura(LocalDate fecha) {
        return fecha != null && fecha.isAfter(LocalDate.now());
    }
    
    public static boolean esFutura(LocalDateTime fecha, LocalDateTime fecha2) {
        return fecha != null && fecha.isAfter(fecha2);
    }

    // --- CONVERSIÓN DE FECHAS ---
    public static String formatear(LocalDate fecha) {
        return fecha != null ? fecha.format(FORMATO_FECHA) : null;
    }

    public static String formatear(LocalDateTime fechaHora) {
        return fechaHora != null ? fechaHora.format(FORMATO_FECHA_HORA) : null;
    }

    public static LocalDate parseFecha(String fechaStr) {
        return LocalDate.parse(fechaStr, FORMATO_FECHA);
    }

    public static LocalDateTime parseFechaHora(String fechaStr) {
        return LocalDateTime.parse(fechaStr, FORMATO_FECHA_HORA);
    }

    // --- OPERACIONES ---
    public static LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha == null ? null : fecha.plusDays(dias);
    }
    
    public static LocalDateTime sumarDias(LocalDateTime fecha, long dias) {
        return fecha.plusDays(dias);
    }
    
    public static LocalDate restarDias(LocalDate fecha, int dias) {
        return fecha == null ? null : fecha.minusDays(dias);
    }

    public static LocalDateTime obtenerInicioDelDia(LocalDate fecha) {
        return fecha != null ? fecha.atStartOfDay() : null;
    }

    public static LocalDateTime obtenerFinDelDia(LocalDate fecha) {
        return fecha != null ? fecha.atTime(LocalTime.MAX) : null;
    }

    // --- CONVERSIÓN JAVA 8 <-> JAVA UTIL ---
    public static Date toDate(LocalDateTime fechaHora) {
        if (fechaHora == null) return null;
        return Date.from(fechaHora.atZone(ZoneId.systemDefault()).toInstant());
    }

    public static LocalDateTime toLocalDateTime(Date date) {
        if (date == null) return null;
        return Instant.ofEpochMilli(date.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
    
	public static Date sumarDiasAFecha(Date date, Integer dias) {
		if(date!=null || dias!=null) {
			Date fechaDate = new Date();
			if(dias == 0)
				return fechaDate;
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");		
	        String fechaString = sdf.format(date);
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	        LocalDate fecha = LocalDate.parse(fechaString, formatter);        
	        LocalDate fechaDespues = fecha.plusDays(dias);
	        String fchStr = fechaDespues.format(formatter);
	        try {
				fechaDate = sdf.parse(fchStr);
			} catch (ParseException e) {
				e.printStackTrace();
			}
	        return fechaDate;	
		}else {
			throw new ValidationException("Estás enviando valores en null");
		}
		
	}
	
	public static String fechaHoraActual() {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        String fechaHoraFormateada = fechaHoraActual.format(formato);
        return fechaHoraFormateada;  
	}
	
	public static String fechaHoraSegMsActual() {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
        String fechaHoraFormateada = fechaHoraActual.format(formato);
        return fechaHoraFormateada;  
	}
	
	public static boolean esVacio(Date fecha) {
		return fecha == null;
	}

}
