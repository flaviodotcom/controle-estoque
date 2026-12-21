package com.github.estoque.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record VendaDTO(
        Long id,
        @NotNull ProdutoDTO produto,
        Integer quantidade,
        LocalDateTime dataVenda,
        BigDecimal total
) {}