package com.jpys.todoapi.common.filter;

import lombok.Data;

@Data
public class BasePageFilter {
	
    private Integer page = 0;        // Pagina actual
    private Integer size = 10;       // Tamano de pagina
    private String sortBy = "";    // Campo de ordenamiento
    private String sortDir = "desc";  // Dirección: asc o desc


}
