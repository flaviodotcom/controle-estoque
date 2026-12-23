package com.github.estoque.mapper;

import com.github.estoque.dto.ItemVendaResponse;
import com.github.estoque.dto.VendaResponse;
import com.github.estoque.entity.ItemVendaEntity;
import com.github.estoque.entity.VendaEntity;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;

import java.util.List;

@ApplicationScoped
@AllArgsConstructor
public class VendaMapper {

    private final ProdutoMapper produtoMapper;

    public VendaResponse toResponse(VendaEntity entity) {
        if (entity == null) {
            return null;
        }

        return VendaResponse.builder()
                .id(entity.getId())
                .itens(toItemResponse(entity.getItens()))
                .dataVenda(entity.getDataVenda())
                .total(entity.getTotal())
                .build();
    }

    private List<ItemVendaResponse> toItemResponse(List<ItemVendaEntity> itens) {
        return itens.stream()
                .map(item -> ItemVendaResponse.builder()
                        .id(item.getId())
                        .produto(produtoMapper.toDTO(item.getProduto()))
                        .quantidade(item.getQuantidade())
                        .precoUnitario(item.getPrecoUnitario())
                        .subtotal(item.getSubtotal())
                        .build())
                .toList();
    }
}
