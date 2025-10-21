package com.jpys.todoapi.common.validation;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

import com.jpys.todoapi.common.validation.anotations.ValidEnum;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EnumValidator implements ConstraintValidator<ValidEnum, String> {
    
    private Set<String> acceptedValues;
    private boolean ignoreCase;
    private boolean allowNull;
    
    @Override
    public void initialize(ValidEnum constraintAnnotation) {
        this.ignoreCase = constraintAnnotation.ignoreCase();
        this.allowNull = constraintAnnotation.allowNull();
        
        this.acceptedValues = Arrays.stream(constraintAnnotation.enumClass().getEnumConstants())
            .map(Enum::name)
            .map(name -> ignoreCase ? name.toUpperCase() : name)
            .collect(Collectors.toSet());
    }
    
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null) {
            return allowNull;
        }
        
        String compareValue = ignoreCase ? value.toUpperCase() : value;
        
        if (!acceptedValues.contains(compareValue)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                String.format("Valor '%s' no es válido. Valores permitidos: %s", 
                    value, String.join(", ", acceptedValues)))
                .addConstraintViolation();
            return false;
        }
        
        return true;
    }
}
