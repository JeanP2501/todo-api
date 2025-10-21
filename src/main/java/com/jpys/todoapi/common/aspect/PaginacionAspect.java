package com.jpys.todoapi.common.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

import com.jpys.todoapi.common.exception.ValidationException;
import com.jpys.todoapi.common.filter.BasePageFilter;
import com.jpys.todoapi.common.utils.IntegerUtil;
import com.jpys.todoapi.common.utils.StringUtil;

@Aspect
@Component
public class PaginacionAspect {
	
    @Before("execution(org.springframework.data.domain.Page com.jpys.todoapi..*.listar(..))")
    public void validarPaginacion(JoinPoint joinPoint) {    	
        for (Object arg : joinPoint.getArgs()) {
            if (arg instanceof BasePageFilter filtro) {
            	if(StringUtil.esVacio(filtro.getSortBy())) {
            		throw new ValidationException("Debes enviar un valor para el ordenamiento en el parametro 'sortBy'");
            	}
            	
                if (IntegerUtil.esMenorQueCero(filtro.getPage()) || 
            		IntegerUtil.esMenorQueCero(filtro.getSize())) {
                    throw new ValidationException("Los parámetros de paginación (page, size) son obligatorios y deben ser válidos.");
                }

                // Validación opcional para sortDir
                if (filtro.getSortDir() != null &&
                    !filtro.getSortDir().equalsIgnoreCase("asc") &&
                    !filtro.getSortDir().equalsIgnoreCase("desc")) {
                    
                    throw new ValidationException("sortDir solo puede ser 'asc' o 'desc'.");
                }
            }
        }
    }

}
