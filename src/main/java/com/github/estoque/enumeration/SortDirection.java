package com.github.estoque.enumeration;

public enum SortDirection {
    ASC,
    DESC;

    public static SortDirection fromString(String value) {
        return value == null
                ? DESC
                : SortDirection.valueOf(value.trim().toUpperCase());
    }
}
