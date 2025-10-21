package com.jpys.todoapi.modules.tarea;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/tarea")
@Slf4j
public class TareaController {
	
	@Autowired private TareaService tareaService;
	
    @GetMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody @Valid TareaCrearRequest req) {
    	return ResponseEntity.ok(tareaService.crear(req));
    }
    
}
