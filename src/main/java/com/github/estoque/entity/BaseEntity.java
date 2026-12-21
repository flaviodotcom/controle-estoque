package com.github.estoque.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntity;

public abstract class BaseEntity extends PanacheEntity {

    public Long getId() {
        return id;
    }
}
