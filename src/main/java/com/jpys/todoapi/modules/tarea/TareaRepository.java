package com.jpys.todoapi.modules.tarea;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
	
	boolean existsByTitulo(String titulo);

}
