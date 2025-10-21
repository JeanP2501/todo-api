package com.jpys.todoapi.common.validation.anotations;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.jpys.todoapi.common.validation.FileValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = FileValidator.class)
@Documented
public @interface ValidFile {
    String message() default "Archivo inválido";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
    
    String[] extensions() default {};
    long maxSize() default Long.MAX_VALUE; // en bytes
    boolean allowEmpty() default false;
}