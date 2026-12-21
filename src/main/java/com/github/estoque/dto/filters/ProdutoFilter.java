package com.github.estoque.dto.filters;

import com.github.estoque.annotation.FilterField;
import com.github.estoque.enumeration.FilterOperator;
import jakarta.ws.rs.QueryParam;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record ProdutoFilter(
        @QueryParam("id")
        @FilterField
        Long id,

        @QueryParam("nome")
        @FilterField(operator = FilterOperator.LIKE)
        String nome,

        @QueryParam("preco")
        @FilterField
        BigDecimal preco,

        @QueryParam("quantidade")
        @FilterField
        Integer quantidade,

        @QueryParam("dataValidade")
        @FilterField
        LocalDateTime dataValidade,

        @QueryParam("dataCadastro")
        @FilterField
        LocalDateTime dataCadastro,

        @QueryParam("dataValidadeInicio")
        @FilterField(field = "dataValidade", operator = FilterOperator.GREATER_THAN_OR_EQUAL)
        LocalDateTime dataValidadeInicio,

        @QueryParam("dataValidadeFim")
        @FilterField(field = "dataValidade", operator = FilterOperator.LESS_THAN)
        LocalDateTime dataValidadeFim
) {}
