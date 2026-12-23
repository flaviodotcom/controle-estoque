package com.github.estoque.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoRequest(
        Long id,
        String nome,
        BigDecimal preco,
        Integer quantidade,
        LocalDateTime dataValidade,
        LocalDateTime dataCadastro
) {}
