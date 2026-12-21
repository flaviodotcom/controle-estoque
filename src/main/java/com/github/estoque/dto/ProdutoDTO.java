package com.github.estoque.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record ProdutoDTO(
        Long id,
        String nome,
        BigDecimal preco,
        Integer quantidade,
        LocalDateTime dataValidade,
        LocalDateTime dataCadastro
) {}
