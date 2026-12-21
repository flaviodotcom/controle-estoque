package com.github.estoque.dto.filters;

import com.github.estoque.annotation.FilterField;
import com.github.estoque.enumeration.FilterOperator;
import jakarta.ws.rs.QueryParam;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VendaFilter(
    @QueryParam("id")
    @FilterField
    Long id,

    @QueryParam("produtoId")
    @FilterField(field = "produto.id")
    Long produtoId,

    @QueryParam("produtoNome")
    @FilterField(field = "produto.nome", operator = FilterOperator.LIKE)
    String produtoNome,

    @QueryParam("quantidade")
    @FilterField
    Integer quantidade,

    @QueryParam("dataVendaInicio")
    @FilterField(field = "dataVenda", operator = FilterOperator.GREATER_THAN_OR_EQUAL)
    LocalDateTime dataVendaInicio,

    @QueryParam("dataVendaFim")
    @FilterField(field = "dataVenda", operator = FilterOperator.LESS_THAN_OR_EQUAL)
    LocalDateTime dataVendaFim,

    @QueryParam("total")
    @FilterField
    BigDecimal total
) {}
