package com.github.estoque.dto.pagination;

import com.github.estoque.enumeration.SortDirection;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.QueryParam;

public record PageRequest(
        @QueryParam("page")
        @DefaultValue("0")
        int page,

        @QueryParam("size")
        @DefaultValue("10")
        int size,

        @QueryParam("sortBy")
        @DefaultValue("receivedAt")
        String sortBy,

        @QueryParam("sort")
        @DefaultValue("DESC")
        SortDirection sort
) {
    public PageRequest {
        if (page < 0) {
            throw new IllegalArgumentException("A página não pode ser negativa");
        }
        if (size <= 0 || size > 100) {
            throw new IllegalArgumentException("O tamanho deve estar entre 1 e 100");
        }
        sort = sort == null ? SortDirection.DESC : sort;
    }
}
