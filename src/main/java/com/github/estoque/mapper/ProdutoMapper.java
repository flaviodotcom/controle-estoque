package com.github.estoque.mapper;

import com.github.estoque.dto.ProdutoDTO;
import com.github.estoque.entity.ProdutoEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoMapper {

    public ProdutoDTO toDTO(ProdutoEntity entity) {
        if (entity == null) {
            return null;
        }

        return ProdutoDTO.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .preco(entity.getPreco())
                .quantidade(entity.getQuantidade())
                .dataValidade(entity.getDataValidade())
                .dataCadastro(entity.getDataCadastro())
                .build();
    }

    public ProdutoEntity toEntity(ProdutoDTO dto) {
        if (dto == null) return null;
        return ProdutoEntity.create(
                dto.nome(),
                dto.preco(),
                dto.quantidade(),
                dto.dataValidade()
        );
    }

    public void updateEntity(ProdutoDTO dto, ProdutoEntity entity) {
        if (dto == null || entity == null) return;
        entity.update(
                dto.nome(),
                dto.preco(),
                dto.quantidade(),
                dto.dataValidade()
        );
    }
}