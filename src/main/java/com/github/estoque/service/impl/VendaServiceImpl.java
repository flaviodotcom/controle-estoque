package com.github.estoque.service.impl;

import com.github.estoque.dto.ItemVendaRequest;
import com.github.estoque.dto.VendaRequest;
import com.github.estoque.dto.VendaResponse;
import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;
import com.github.estoque.entity.VendaEntity;
import com.github.estoque.mapper.VendaMapper;
import com.github.estoque.repository.VendaRepository;
import com.github.estoque.service.ProdutoService;
import com.github.estoque.service.VendaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@ApplicationScoped
public class VendaServiceImpl implements VendaService {

    private final VendaMapper mapper;
    private final VendaRepository vendaRepository;
    private final ProdutoService produtoService;

    @Override
    public PageResponse<VendaResponse> findByFilters(VendaFilter filters, PageRequest pageRequest) {
        return PageResponse.from(
                vendaRepository.findByFilters(filters, pageRequest),
                pageRequest
        ).map(mapper::toResponse);
    }

    @Override
    public VendaResponse findById(Long id) {
        return vendaRepository.findByIdOptional(id)
                .map(mapper::toResponse)
                .orElseThrow(NotFoundException::new);
    }

    /**
     * Registra a venda.
     * Atualiza o estoque quando o produto é vendido.
     *
     * @param vendaRequest Dados da nova venda.
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public VendaResponse save(VendaRequest vendaRequest) {
        var venda = VendaEntity.create();
        for (ItemVendaRequest item : vendaRequest.itens()) {
            var produto = produtoService.findByIdInternal(item.produtoId());
            venda.addItem(produto, item.quantidade());
        }
        vendaRepository.persist(venda);
        return mapper.toResponse(venda);
    }
}
