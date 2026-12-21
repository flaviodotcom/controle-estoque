package com.github.estoque.service.impl;

import com.github.estoque.dto.ProdutoDTO;
import com.github.estoque.dto.filters.ProdutoFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;
import com.github.estoque.entity.ProdutoEntity;
import com.github.estoque.enumeration.SortDirection;
import com.github.estoque.exception.DataCadastroAlteracaoException;
import com.github.estoque.mapper.ProdutoMapper;
import com.github.estoque.repository.ProdutoRepository;
import com.github.estoque.service.ProdutoService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@ApplicationScoped
@AllArgsConstructor
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ProdutoMapper mapper;

    @Override
    public PageResponse<ProdutoDTO> findByFilters(ProdutoFilter filters, PageRequest pageRequest) {
        return PageResponse.from(
                produtoRepository.findByFilters(filters, pageRequest),
                pageRequest
        ).map(mapper::toDTO);
    }

    @Override
    public ProdutoDTO findById(Long id) {
        return produtoRepository.findByIdOptional(id)
                .map(mapper::toDTO)
                .orElseThrow(NotFoundException::new);
    }

    @Override
    public ProdutoEntity findByIdInternal(Long id) {
        return produtoRepository.findByIdOptional(id).orElseThrow(NotFoundException::new);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public ProdutoDTO save(ProdutoDTO produto) {
        var produtoEntity = mapper.toEntity(produto);
        produtoRepository.persist(produtoEntity);
        return mapper.toDTO(produtoEntity);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public void update(Long id, ProdutoDTO produtoDTO) {
        if (produtoDTO.dataCadastro() != null) {
            throw new DataCadastroAlteracaoException("Não é possível alterar a data de cadastro de um produto");
        }
        var produto = produtoRepository.findById(id);
        mapper.updateEntity(produtoDTO, produto);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public void delete(Long id) {
        this.findById(id);
        produtoRepository.deleteById(id);
    }

    @Override
    public PageResponse<ProdutoDTO> vencimentoChegando() {
        LocalDateTime now = LocalDateTime.now();
        return buscarPorValidade(
                ProdutoFilter.builder()
                        .dataValidadeInicio(now)
                        .dataValidadeFim(now.plusDays(7))
                        .build()
        );
    }

    @Override
    public PageResponse<ProdutoDTO> produtosVencidos() {
        return buscarPorValidade(
                ProdutoFilter.builder()
                        .dataValidadeFim(LocalDateTime.now())
                        .build()
        );
    }

    private PageResponse<ProdutoDTO> buscarPorValidade(ProdutoFilter filters) {
        PageRequest pageRequest = new PageRequest(
                0,
                Integer.MAX_VALUE,
                "dataValidade",
                SortDirection.ASC
        );
        return this.findByFilters(filters, pageRequest);
    }
}
