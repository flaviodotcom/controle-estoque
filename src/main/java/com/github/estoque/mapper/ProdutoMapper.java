package com.github.estoque.mapper;

import com.github.estoque.dto.ProdutoRequest;
import com.github.estoque.dto.ProdutoResponse;
import com.github.estoque.entity.ProdutoEntity;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoMapper {

    public ProdutoResponse toDTO(ProdutoEntity entity) {
        if (entity == null) {
            return null;
        }

        return ProdutoResponse.builder()
                .id(entity.getId())
                .nome(entity.getNome())
                .preco(entity.getPreco())
                .quantidade(entity.getQuantidade())
                .dataValidade(entity.getDataValidade())
                .dataCadastro(entity.getDataCadastro())
                .build();
    }

    public ProdutoEntity toEntity(ProdutoRequest produto) {
        if (produto == null) return null;
        return ProdutoEntity.create(
                produto.nome(),
                produto.preco(),
                produto.quantidade(),
                produto.dataValidade(),
                produto.dataCadastro()
        );
    }

    public void updateEntity(ProdutoRequest produto, ProdutoEntity entity) {
        if (produto == null || entity == null) return;
        entity.update(
                produto.nome(),
                produto.preco(),
                produto.quantidade(),
                produto.dataValidade(),
                produto.dataCadastro()
        );
    }
}