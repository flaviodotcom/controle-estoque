package com.github.estoque.entity;

import com.github.estoque.exception.QuantidadeInvalidaException;
import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "venda")
public class VendaEntity extends PanacheEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false)
    private ProdutoEntity produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "data_venda", nullable = false)
    private LocalDateTime dataVenda;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal total;

    public VendaEntity(ProdutoEntity produto, Integer quantidade) {
        this.produto = Objects.requireNonNull(produto);
        this.quantidade = Objects.requireNonNull(quantidade);
        if (quantidade <= 0) throw new QuantidadeInvalidaException("A quantidade deve ser maior que zero");
        this.dataVenda = LocalDateTime.now();
        this.total = produto.getPreco().multiply(BigDecimal.valueOf(quantidade));
    }
}
