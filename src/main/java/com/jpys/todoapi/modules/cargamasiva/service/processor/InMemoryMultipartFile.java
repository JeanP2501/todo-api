package com.jpys.todoapi.modules.cargamasiva.service.processor;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import org.springframework.web.multipart.MultipartFile;

/**
 * Implementación de MultipartFile en memoria
 * Permite usar byte[] como si fuera un archivo subido
 */
public class InMemoryMultipartFile implements MultipartFile {
    
    private final byte[] content;
    private final String name;
    
    public InMemoryMultipartFile(byte[] content, String name) {
        this.content = content;
        this.name = name;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getOriginalFilename() {
        return name;
    }
    
    @Override
    public String getContentType() {
        return "text/csv";
    }
    
    @Override
    public boolean isEmpty() {
        return content == null || content.length == 0;
    }
    
    @Override
    public long getSize() {
        return content.length;
    }
    
    @Override
    public byte[] getBytes() throws IOException {
        return content;
    }
    
    @Override
    public InputStream getInputStream() throws IOException {
        return new ByteArrayInputStream(content);
    }
    
    @Override
    public void transferTo(File dest) throws IOException, IllegalStateException {
        try (FileOutputStream fos = new FileOutputStream(dest)) {
            fos.write(content);
        }
    }

}
