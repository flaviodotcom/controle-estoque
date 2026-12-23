package com.github.estoque.service;

import com.github.estoque.dto.ProdutoRequest;
import com.github.estoque.dto.ProdutoResponse;
import com.github.estoque.dto.filters.ProdutoFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;
import com.github.estoque.entity.ProdutoEntity;

public interface ProdutoService {

    ProdutoResponse save(ProdutoRequest produto);

    PageResponse<ProdutoResponse> findByFilters(ProdutoFilter filters, PageRequest pageRequest);

    ProdutoResponse findById(Long id);

    ProdutoEntity findByIdInternal(Long id);

    void update(Long id, ProdutoRequest produto);

    void delete(Long id);

    PageResponse<ProdutoResponse> vencimentoChegando();

    PageResponse<ProdutoResponse> produtosVencidos();
}
