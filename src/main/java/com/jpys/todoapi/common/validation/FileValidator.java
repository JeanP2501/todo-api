package com.jpys.todoapi.common.validation;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.jpys.todoapi.common.validation.anotations.ValidFile;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class FileValidator implements ConstraintValidator<ValidFile, MultipartFile> {
    
    private List<String> allowedExtensions;
    private long maxSize;
    private boolean allowEmpty;
    
    @Override
    public void initialize(ValidFile constraintAnnotation) {
        this.allowedExtensions = Arrays.asList(constraintAnnotation.extensions());
        this.maxSize = constraintAnnotation.maxSize();
        this.allowEmpty = constraintAnnotation.allowEmpty();
    }
    
    @Override
    public boolean isValid(MultipartFile file, ConstraintValidatorContext context) {
        // Validar si el archivo esta vacio
        if (file == null || file.isEmpty()) {
            return allowEmpty;
        }
        
        // Validar tamanio
        if (file.getSize() > maxSize) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(
                String.format("El archivo excede el tamaño máximo permitido de %d bytes", maxSize))
                .addConstraintViolation();
            return false;
        }
        
        // Validar extension
        if (!allowedExtensions.isEmpty()) {
            String fileName = file.getOriginalFilename();
            if (fileName == null || !hasValidExtension(fileName)) {
                context.disableDefaultConstraintViolation();
                context.buildConstraintViolationWithTemplate(
                    String.format("Extensión de archivo no permitida. Extensiones válidas: %s", 
                        String.join(", ", allowedExtensions)))
                    .addConstraintViolation();
                return false;
            }
        }
        
        return true;
    }
    
    private boolean hasValidExtension(String fileName) {
        String extension = getFileExtension(fileName).toLowerCase();
        return allowedExtensions.stream()
            .map(String::toLowerCase)
            .anyMatch(ext -> ext.equals(extension));
    }
    
    private String getFileExtension(String fileName) {
        int lastDotIndex = fileName.lastIndexOf('.');
        return lastDotIndex == -1 ? "" : fileName.substring(lastDotIndex + 1);
    }
}