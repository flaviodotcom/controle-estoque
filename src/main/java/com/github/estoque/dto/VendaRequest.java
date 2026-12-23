package com.github.estoque.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record VendaRequest(
        @NotEmpty
        List<@Valid ItemVendaRequest> itens
) {}
