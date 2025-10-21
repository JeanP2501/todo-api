package com.jpys.todoapi.modules.cargamasiva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jpys.todoapi.modules.cargamasiva.enums.UploadStatus;
import com.jpys.todoapi.modules.cargamasiva.model.entity.CargaMasiva;

public interface CargaMasivaRepository extends JpaRepository<CargaMasiva, Integer> {
	
    List<CargaMasiva> findByCreadoPorOrderByFechaCreacionDesc(Integer userId);
    
    List<CargaMasiva> findByEstadoCargaIn(List<UploadStatus> statuses);
    
}
