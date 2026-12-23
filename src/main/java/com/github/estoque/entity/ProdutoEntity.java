package com.github.estoque.entity;

import com.github.estoque.entity.validator.ProdutoValidator;
import com.github.estoque.exception.EstoqueInsuficienteException;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "produto")
public class ProdutoEntity extends BaseEntity {

    @NotBlank(message = "Insira o nome do produto")
    @Column(nullable = false)
    private String nome;

    @NotNull(message = "Insira o preço do produto")
    @DecimalMin(value = "0.01", message = "O preço do produto precisa ser maior que 0")
    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal preco;

    @NotNull(message = "Insira a quantidade do produto")
    @PositiveOrZero(message = "A quantidade de produtos não pode ser negativa")
    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "data_validade")
    private LocalDateTime dataValidade;

    @Column(name = "data_cadastro")
    private LocalDateTime dataCadastro;

    @Version
    private Long version;

    public void reduzirEstoque(Integer quantidade) {
        ProdutoValidator.validarQuantidadeEstoque(quantidade);
        if (this.quantidade < quantidade) {
            throw new EstoqueInsuficienteException("A quantidade do produto não está disponível no estoque");
        }
        this.quantidade -= quantidade;
    }

    public static ProdutoEntity create(String nome, BigDecimal preco, Integer quantidade,
                                       LocalDateTime dataValidade, LocalDateTime dataCadastro) {
        ProdutoEntity produto = new ProdutoEntity();
        produto.update(nome, preco, quantidade, dataValidade, dataCadastro);
        return produto;
    }

    public void update(String nome, BigDecimal preco, Integer quantidade, LocalDateTime dataValidade,
                       LocalDateTime dataCadastro) {
        ProdutoValidator.validarDados(nome, preco, quantidade, dataCadastro);
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
        this.dataValidade = dataValidade;
    }

    @PrePersist
    public void prePersist() {
        if (this.dataCadastro == null || this.id == null) {
            this.dataCadastro = LocalDateTime.now();
        }
    }
}
