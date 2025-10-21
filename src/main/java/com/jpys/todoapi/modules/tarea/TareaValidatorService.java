package com.jpys.todoapi.modules.tarea;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.jpys.todoapi.common.exception.BusinessValidationException;
import com.jpys.todoapi.common.exception.response.DetailResponse;
import com.jpys.todoapi.common.validation.BusinessValidator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TareaValidatorService {
	
    private final TareaRepository repository;
    private final BusinessValidator validator;

//	public TareaCrearRequest validarCrear(TareaCrearRequest req) {
//		
//        validator
//            .validate(
//                !repository.existsByTitulo(req.getTitulo()),
//                "email",
//                "El email ya está registrado",
//                req.getTitulo()
//            )
//            .validate(
//                req.getOrden() > 0,
//                "edad",
//                "El usuario debe ser mayor a 0",
//                req.getOrden()
//            )
//            .validate(
//                req.getParentId() == null || req.getParentId() > 0,
//                "salario",
//                "El salario debe ser mayor a 0",
//                req.getParentId()
//            )
//            .throwIfHasErrors();
//		
//		return req;
//	}
//	
//	public void validarCrear(TareaCrearRequest request) {
//	List<DetailResponse> errores = new ArrayList<>();
//        
//        // ========== VALIDACIONES DE CABECERA ==========
//        
//        if (request.getFechaInicio().isBefore(LocalDateTime.now())) {
//            errores.add(DetailResponse.builder()
//                .section("cabecera")
//                .field("fecha")
//                .path("fecha")
//                .message("La fecha no puede ser anterior a hoy")
//                .rejectedValue(request.getFechaInicio())
//                .build());
//        }
//        
//        if (!repository.existsByTitulo(request.getTitulo())) {
//            errores.add(DetailResponse.builder()
//                .section("cabecera")
//                .field("cliente")
//                .path("cliente")
//                .message("El cliente no existe en el sistema")
//                .rejectedValue(request.getTitulo())
//                .build());
//        }
//        
//        // ========== VALIDACIONES DE DETALLE ==========
//        
//        for (int i = 0; i < request.getDetalles().size(); i++) {
//            PedidoDetalleRequest detalle = request.getDetalles().get(i);
//            
//            // Validación 1: Producto existe
//            if (!productoRepository.existsByCodigo(detalle.getCodigoProducto())) {
//                errores.add(DetailResponse.builder()
//                    .section("detalle")
//                    .field("codigoProducto")
//                    .index(i)
//                    .path(String.format("detalles[%d].codigoProducto", i))
//                    .message("El producto no existe")
//                    .rejectedValue(detalle.getCodigoProducto())
//                    .build());
//            } else {
//                // Validación 2: Stock disponible
//                Producto producto = productoRepository.findByCodigo(detalle.getCodigoProducto()).get();
//                
//                if (producto.getStock() < detalle.getCantidad()) {
//                    errores.add(DetailResponse.builder()
//                        .section("detalle")
//                        .field("cantidad")
//                        .index(i)
//                        .path(String.format("detalles[%d].cantidad", i))
//                        .message(String.format("Stock insuficiente. Disponible: %d", producto.getStock()))
//                        .rejectedValue(detalle.getCantidad())
//                        .build());
//                }
//                
//                // Validación 3: Precio correcto
//                if (detalle.getPrecio().compareTo(producto.getPrecio()) != 0) {
//                    errores.add(DetailResponse.builder()
//                        .section("detalle")
//                        .field("precio")
//                        .index(i)
//                        .path(String.format("detalles[%d].precio", i))
//                        .message(String.format("El precio no coincide. Precio actual: %s", producto.getPrecio()))
//                        .rejectedValue(detalle.getPrecio())
//                        .build());
//                }
//            }
//            
//            // Validación 4: Cantidad mínima
//            if (detalle.getCantidad() != null && detalle.getCantidad() < 5) {
//                errores.add(DetailResponse.builder()
//                    .section("detalle")
//                    .field("cantidad")
//                    .index(i)
//                    .path(String.format("detalles[%d].cantidad", i))
//                    .message("La cantidad mínima por producto es 5 unidades")
//                    .rejectedValue(detalle.getCantidad())
//                    .build());
//            }
//        }
//        
//        // ========== VALIDACIÓN DE DUPLICADOS EN DETALLE ==========
//        
//        Map<String, List<Integer>> productosPorCodigo = new HashMap<>();
//        for (int i = 0; i < request.getDetalles().size(); i++) {
//            String codigo = request.getDetalles().get(i).getCodigoProducto();
//            productosPorCodigo.computeIfAbsent(codigo, k -> new ArrayList<>()).add(i);
//        }
//        
//        productosPorCodigo.forEach((codigo, indices) -> {
//            if (indices.size() > 1) {
//                for (Integer index : indices) {
//                    errores.add(DetailResponse.builder()
//                        .section("detalle")
//                        .field("codigoProducto")
//                        .index(index)
//                        .path(String.format("detalles[%d].codigoProducto", index))
//                        .message(String.format("Producto duplicado en índices: %s", indices))
//                        .rejectedValue(codigo)
//                        .build());
//                }
//            }
//        });
//        
//        // Lanzar excepción si hay errores
//        if (!errores.isEmpty()) {
//            throw new BusinessValidationException(errores);
//        }
//    }

}
