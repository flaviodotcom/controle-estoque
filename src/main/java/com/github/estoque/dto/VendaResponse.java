package com.github.estoque.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
public record VendaResponse(
        Long id,
        List<ItemVendaResponse> itens,
        LocalDateTime dataVenda,
        BigDecimal total
) {}