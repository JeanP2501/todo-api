package com.jpys.todoapi.modules.cargamasiva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpys.todoapi.modules.cargamasiva.model.entity.CargaMasivaError;

public interface CargaMasivaErrorRepository extends JpaRepository<CargaMasivaError, Integer> {
	
    List<CargaMasivaError> findByCargaMasivaId(Integer cargaMasivaId);
    
    long countByCargaMasivaId(Integer cargaMasivaId);

}
