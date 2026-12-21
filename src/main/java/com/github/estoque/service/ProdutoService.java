package com.github.estoque.service;

import com.github.estoque.dto.ProdutoDTO;
import com.github.estoque.dto.filters.ProdutoFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;
import com.github.estoque.entity.ProdutoEntity;

public interface ProdutoService {

    ProdutoDTO save(ProdutoDTO produto);

    PageResponse<ProdutoDTO> findByFilters(ProdutoFilter filters, PageRequest pageRequest);

    ProdutoDTO findById(Long id);

    ProdutoEntity findByIdInternal(Long id);

    void update(Long id, ProdutoDTO produto);

    void delete(Long id);

    PageResponse<ProdutoDTO> vencimentoChegando();

    PageResponse<ProdutoDTO> produtosVencidos();
}
