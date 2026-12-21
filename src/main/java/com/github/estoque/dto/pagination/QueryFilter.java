package com.github.estoque.dto.pagination;

import java.util.List;
import java.util.Map;

public record QueryFilter(
        String query,
        Map<String, Object> parameters,
        List<String> fields
) {}
