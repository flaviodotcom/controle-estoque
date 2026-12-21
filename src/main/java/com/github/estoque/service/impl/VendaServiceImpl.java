package com.github.estoque.service.impl;

import com.github.estoque.dto.VendaDTO;
import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.PageResponse;
import com.github.estoque.entity.VendaEntity;
import com.github.estoque.mapper.VendaMapper;
import com.github.estoque.repository.ProdutoRepository;
import com.github.estoque.repository.VendaRepository;
import com.github.estoque.service.VendaService;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@ApplicationScoped
public class VendaServiceImpl implements VendaService {

    private final VendaMapper mapper;
    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;

    @Override
    public PageResponse<VendaDTO> findByFilters(VendaFilter filters, PageRequest pageRequest) {
        return PageResponse.from(
                vendaRepository.findByFilters(filters, pageRequest),
                pageRequest
        ).map(mapper::toDTO);
    }

    @Override
    public VendaDTO findById(Long id) {
        return vendaRepository.findByIdOptional(id)
                .map(mapper::toDTO)
                .orElseThrow(NotFoundException::new);
    }

    /**
     * Registra a venda no banco de dados.
     * Atualiza o estoque quando o produto é vendido.
     *
     * @param novaVenda Dados da nova venda.
     */
    @Override
    @Transactional(rollbackOn = Exception.class)
    public VendaDTO save(VendaDTO novaVenda) {
        var produto = produtoRepository.findById(novaVenda.produto().id());
        if (produto == null) {
            throw new EntityNotFoundException("Produto não encontrado");
        }
        produto.reduzirEstoque(novaVenda.quantidade());
        var venda = new VendaEntity(produto, novaVenda.quantidade());
        venda.persist();
        return mapper.toDTO(venda);
    }
}
