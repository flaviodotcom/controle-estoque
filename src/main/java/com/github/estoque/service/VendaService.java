package com.github.estoque.service;

import com.github.estoque.dto.VendaRequest;
import com.github.estoque.dto.VendaResponse;
import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;

public interface VendaService {
    PageResponse<VendaResponse> findByFilters(VendaFilter filters, PageRequest pageRequest);
    VendaResponse findById(Long id);
    VendaResponse save(VendaRequest vendaRequest);
}
