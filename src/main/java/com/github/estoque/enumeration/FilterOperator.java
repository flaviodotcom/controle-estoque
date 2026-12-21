package com.github.estoque.enumeration;

import lombok.Getter;

@Getter
public enum FilterOperator {
    EQUAL("="),
    LIKE("LIKE"),
    GREATER_THAN(">"),
    GREATER_THAN_OR_EQUAL(">="),
    LESS_THAN("<"),
    LESS_THAN_OR_EQUAL("<=");

    private final String operator;

    FilterOperator(String operator) {
        this.operator = operator;
    }
}
