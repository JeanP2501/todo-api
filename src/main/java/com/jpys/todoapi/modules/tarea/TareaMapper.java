package com.jpys.todoapi.modules.tarea;

import java.util.List;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TareaMapper {
	
    // Entity to DTO
    TareaDto entityToDto(Tarea entity);
    List<TareaDto> entityListToDtoList(List<Tarea> entities);
    
    // DTO to Entity
    Tarea dtoToEntity(TareaDto dto);
    List<Tarea> dtoListToEntityList(List<TareaDto> dtos);
    
    // Request to Entity    
    Tarea requestCrtToEntity(TareaCrearRequest request);
    List<Tarea> requestCrtListToEntityList(List<TareaCrearRequest> requests);
    
    Tarea requestUpdToEntity(TareaUpdRequest request);
    List<Tarea> requestUpdListToEntityList(List<TareaUpdRequest> requests);
    
    // Entity to Response
    TareaResponse entityToResponse(Tarea entity);
    List<TareaResponse> entityListToResponseList(List<Tarea> entities);
    
    // DTO to Response
    TareaResponse dtoToResponse(TareaDto dto);
    List<TareaResponse> dtoListToResponseList(List<TareaDto> dtos);
    
    // Projection to DTO
    TareaDto projectionToDto(TareaProjection projection);
    List<TareaDto> projectionListToDtoList(List<TareaProjection> projections);
    
    // Projection to Response
    TareaResponse projectionToResponse(TareaProjection projection);
    List<TareaResponse> projectionListToResponseList(List<TareaProjection> projections);    
    
}
