package com.jpys.todoapi.modules.tarea;

import org.springframework.data.domain.Page;

public interface TareaService {
	
	TareaResponse crearBase(TareaCrearRequest req);
	TareaResponse crear(TareaCrearRequest req);
//	List<TareaResponse> crearVarios(List<TareaCrearRequest> req);
	TareaResponse actualizarBase(TareaUpdRequest req);
	TareaResponse actualizar(TareaUpdRequest req);
//	List<TareaResponse> actualizarVarios(List<TareaUpdRequest> req);
	TareaResponse obtener(Long id);
	void eliminar(Long id);
	void inactivar(Long id);
	Page<TareaResponse> paginado(TareaPagFilter filter);
//	Page<TareaResponse> selector(TareaSelFilter filter);
}
