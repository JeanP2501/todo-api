package com.jpys.todoapi.common.utils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public final class LocalDateUtil {
	
	private LocalDateUtil() {}
	

    // --- FORMATOS ---
    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    public static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    // --- COMPARACIONES ---
    public static boolean fechaEsMenor(LocalDateTime fch, LocalDateTime fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");
        return fch.isBefore(fchComparar);
    }

    public static boolean fechaEsMayor(LocalDateTime fch, LocalDateTime fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");
        return fch.isAfter(fchComparar);
    }

    public static boolean fechaEsIgual(LocalDateTime fch, LocalDateTime fchComparar) {
        if (fch == null || fchComparar == null)
            throw new NullPointerException("Las fechas no pueden ser nulas");
        return fch.isEqual(fchComparar);
    }

    // --- VALIDACIONES ---
    public static boolean esFechaPasada(LocalDate fecha) {
        return fecha != null && fecha.isBefore(LocalDate.now());
    }

    public static boolean esHoy(LocalDate fecha) {
        return fecha != null && fecha.isEqual(LocalDate.now());
    }

    public static boolean esFutura(LocalDate fecha) {
        return fecha != null && fecha.isAfter(LocalDate.now());
    }

    // --- CONVERSIÓN DE FECHAS ---
    
    /**
     * @param fecha
     * @return un string y la fecha con formato "yyyy-MM-dd" ejemplo "2025-01-31"
     */
    public static String formatear(LocalDate fecha) {
        return fecha != null ? fecha.format(FORMATO_FECHA) : null;
    }

    /**
     * @param fechaHora
     * @return un string y la fecha con formato "yyyy-MM-dd HH:mm:ss" ejemplo "2025-01-31 09:55:30"
     */
    public static String formatear(LocalDateTime fechaHora) {
        return fechaHora != null ? fechaHora.format(FORMATO_FECHA_HORA) : null;
    }

    /**
     * @param fechaStr
     * @return un LocalDate y la fecha con formato "yyyy-MM-dd" ejemplo "2025-01-31"
     */
    public static LocalDate parseFecha(String fechaStr) {
        return LocalDate.parse(fechaStr, FORMATO_FECHA);
    }
    
    /**
     * @param fechaStr
     * @return un LocalDate y la fecha con formato "yyyy-MM-dd" ejemplo "2025-01-31"
     */
    public static LocalDateTime parseFechaL(String fechaStr) {
        return parseFechaHora(fechaStr + " 00:00:00");
    }

    /**
     * @param fechaStr
     * @return un LocalDate y la fecha con formato "yyyy-MM-dd HH:mm:ss" ejemplo "2025-01-31 09:55:30"
     */
    public static LocalDateTime parseFechaHora(String fechaStr) {
        return LocalDateTime.parse(fechaStr, FORMATO_FECHA_HORA);
    }

    // --- OPERACIONES ---
    public static LocalDate sumarDias(LocalDate fecha, int dias) {
        return fecha == null ? null : fecha.plusDays(dias);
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

    // --- SUMAR DIAS A FECHA (LocalDateTime) ---
    public static LocalDateTime sumarDiasAFecha(LocalDateTime fecha, int dias) {
        if (fecha == null) throw new IllegalArgumentException("La fecha no puede ser nula");
        return fecha.plusDays(dias);
    }

    // --- FECHA/HORA ACTUAL EN FORMATO yyyyMMddHHmmss ---
    public static String fechaHoraActual() {
        LocalDateTime fechaHoraActual = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
        return fechaHoraActual.format(formato);
    }

    // --- VALIDACIÓN DE VACÍO ---
    public static boolean esVacio(LocalDateTime fecha) {
        return fecha == null;
    }
    
    public static boolean esVacio(LocalDate fecha) {
        return fecha == null;
    }
    
    public static LocalDateTime dateALocalDate(Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant()
                   .atZone(ZoneId.systemDefault())
                   .toLocalDateTime();
    }
    
    public static LocalDate obtenerPrimerDiaDelMesActual() {
        return LocalDate.now().withDayOfMonth(1);
    }
    
    public static String obtenerPrimerDia() {
    	LocalDate primerDiaMes = obtenerPrimerDiaDelMesActual();
    	return primerDiaMes + " 00:00:00";
    }
    
    public static String fechaHoraFormat(LocalDateTime fecha, String format) {        
        DateTimeFormatter formato = DateTimeFormatter.ofPattern(format);
        return fecha.format(formato);
    }
    
    public static String fechaHoraFormat(LocalDate fecha, String format) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
        return fecha.format(formatter);
    }
    
}