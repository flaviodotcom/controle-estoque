package com.github.estoque.service;

import com.github.estoque.dto.ProdutoDTO;
import com.github.estoque.dto.filters.ProdutoFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;

public interface ProdutoService {

    ProdutoDTO save(ProdutoDTO produto);

    PageResponse<ProdutoDTO> findByFilters(ProdutoFilter filters, PageRequest pageRequest);

    ProdutoDTO findById(Long id);

    void update(Long id, ProdutoDTO produto);

    void delete(Long id);

    PageResponse<ProdutoDTO> vencimentoChegando();

    PageResponse<ProdutoDTO> produtosVencidos();
}
