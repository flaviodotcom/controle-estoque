package com.github.estoque.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(name = "venda")
public class VendaEntity extends BaseEntity {

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVendaEntity> itens = new ArrayList<>();

    @Column(name = "data_venda", nullable = false)
    private LocalDateTime dataVenda;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    public static VendaEntity create() {
        VendaEntity venda = new VendaEntity();
        venda.dataVenda = LocalDateTime.now();
        return venda;
    }

    public void addItem(ProdutoEntity produto, Integer quantidade) {
        Objects.requireNonNull(produto, "O produto é obrigatório");
        produto.reduzirEstoque(quantidade);
        var item = new ItemVendaEntity(this, produto, quantidade);
        this.itens.add(item);
        recalcularTotal();
    }

    private void recalcularTotal() {
        this.total = itens.stream()
                .map(ItemVendaEntity::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
