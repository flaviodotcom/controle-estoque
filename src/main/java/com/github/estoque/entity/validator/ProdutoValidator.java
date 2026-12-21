package com.github.estoque.entity.validator;

import com.github.estoque.exception.QuantidadeInvalidaException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
public final class ProdutoValidator {

    public static void validarDados(String nome, BigDecimal preco, Integer quantidade) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório");
        }
        if (preco == null || preco.compareTo(new BigDecimal("0.01")) < 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero");
        }
        if (quantidade == null || quantidade < 0) {
            throw new QuantidadeInvalidaException("A quantidade não pode ser negativa");
        }
    }

    public static void validarQuantidadeEstoque(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new QuantidadeInvalidaException("A quantidade deve ser maior que zero");
        }
    }
}
