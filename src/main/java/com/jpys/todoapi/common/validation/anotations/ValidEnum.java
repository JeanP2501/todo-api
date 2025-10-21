package com.jpys.todoapi.common.validation.anotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.jpys.todoapi.common.validation.EnumValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = EnumValidator.class)
@Documented
public @interface ValidEnum {
    String message() default "Valor no válido para el enum";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    
    Class<? extends Enum<?>> enumClass();
    boolean ignoreCase() default true;
    boolean allowNull() default false;
}