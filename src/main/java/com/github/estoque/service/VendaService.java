package com.github.estoque.service;

import com.github.estoque.dto.VendaDTO;
import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;

public interface VendaService {
    PageResponse<VendaDTO> findByFilters(VendaFilter filters, PageRequest pageRequest);
    VendaDTO findById(Long id);
    VendaDTO save(VendaDTO novaVenda);
}
