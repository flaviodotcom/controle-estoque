package com.github.estoque.dto;

import lombok.Builder;

import java.math.BigDecimal;

@Builder
public record ItemVendaResponse(
        Long id,
        ProdutoResponse produto,
        Integer quantidade,
        BigDecimal precoUnitario,
        BigDecimal subtotal
) {}
