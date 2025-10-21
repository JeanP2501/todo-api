package com.jpys.todoapi.common.validation;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.jpys.todoapi.common.exception.BusinessValidationException;
import com.jpys.todoapi.common.exception.response.DetailResponse;

@Component
public class BusinessValidator {

    private final List<DetailResponse> errors = new ArrayList<>();
    
    public BusinessValidator validate(boolean condition, String field, String message) {
        if (!condition) {
            errors.add(DetailResponse.builder()
                .field(field)
                .message(message)
                .build());
        }
        return this;
    }
    
    public BusinessValidator validate(boolean condition, String field, String message, Object rejectedValue) {
        if (!condition) {
            errors.add(DetailResponse.builder()
                .field(field)
                .message(message)
                .rejectedValue(rejectedValue)
                .build());
        }
        return this;
    }
    
    public void throwIfHasErrors() {
        if (!errors.isEmpty()) {
            List<DetailResponse> errorsCopy = new ArrayList<>(errors);
            errors.clear(); // Limpiar para próximas validaciones
            throw new BusinessValidationException(errorsCopy);
        }
    }
    
    public boolean hasErrors() {
        return !errors.isEmpty();
    }
    
    public List<DetailResponse> getErrors() {
        return new ArrayList<>(errors);
    }
    
    public void clear() {
        errors.clear();
    }
	
}
