package com.github.estoque.mapper;

import com.github.estoque.dto.VendaDTO;
import com.github.estoque.entity.VendaEntity;
import jakarta.enterprise.context.ApplicationScoped;
import lombok.AllArgsConstructor;
import org.mapstruct.Mapper;

import java.util.List;

@ApplicationScoped
@AllArgsConstructor
public class VendaMapper {

    private final ProdutoMapper produtoMapper;

    public VendaDTO toDTO(VendaEntity entity) {
        if (entity == null) return null;
        return VendaDTO.builder()
                .id(entity.getId())
                .produto(produtoMapper.toDTO(entity.getProduto()))
                .quantidade(entity.getQuantidade())
                .dataVenda(entity.getDataVenda())
                .total(entity.getTotal())
                .build();
    }
}
