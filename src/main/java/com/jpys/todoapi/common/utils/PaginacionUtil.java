package com.jpys.todoapi.common.utils;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import com.jpys.todoapi.common.filter.BasePageFilter;

public class PaginacionUtil {
	
    public static Pageable construirPageable(BasePageFilter filter) {
        Sort sort = Sort.by(Sort.Direction.fromString(filter.getSortDir()), filter.getSortBy());
        return PageRequest.of(filter.getPage(), filter.getSize(), sort);
    }

    public static Pageable construirPageable(BasePageFilter filter, String sortBy) {
        Sort sort = Sort.by(Sort.Direction.fromString(filter.getSortDir()), sortBy);
        return PageRequest.of(filter.getPage(), filter.getSize(), sort);
    }
}
