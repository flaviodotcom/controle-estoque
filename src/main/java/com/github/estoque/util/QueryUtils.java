package com.github.estoque.util;

import com.github.estoque.annotation.FilterField;
import com.github.estoque.dto.pagination.QueryFilter;
import com.github.estoque.enumeration.FilterOperator;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.lang.reflect.RecordComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class QueryUtils {

    public static QueryFilter build(Object filters) {
        if (filters == null || !filters.getClass().isRecord()) {
            throw new IllegalArgumentException("O objeto de filtros deve ser um record");
        }
        StringJoiner query = new StringJoiner(" AND ");
        Map<String, Object> parameters = new HashMap<>();
        List<String> fields = new ArrayList<>();
        extract(filters.getClass(), filters, "", query, parameters, fields);
        return new QueryFilter(
                query.length() == 0 ? "1=1" : query.toString(),
                Map.copyOf(parameters),
                List.copyOf(fields)
        );
    }

    public static QueryFilter build(Object filters, String sortBy, String sortDirection) {
        QueryFilter filter = build(filters);
        if (!filter.fields().contains(sortBy)) {
            throw new IllegalArgumentException("Campo de ordenação inválido: " + sortBy);
        }
        if (!List.of("ASC", "DESC").contains(sortDirection.toUpperCase())) {
            throw new IllegalArgumentException("Direção de ordenação inválida: " + sortDirection);
        }
        String query = filter.query() + " ORDER BY " + sortBy + " " + sortDirection.toUpperCase();
        return new QueryFilter(query, filter.parameters(), filter.fields());
    }

    private static void extract(Class<?> type, Object source, String prefix, StringJoiner conditions,
                                Map<String, Object> parameters, List<String> fields) {
        for (RecordComponent component : type.getRecordComponents()) {
            FilterField filterField = component.getAnnotation(FilterField.class);
            Object value = getValue(component, source);

            if (filterField != null) {
                String fieldPrefix = filterField.prefix().isBlank()
                        ? prefix
                        : filterField.prefix();

                String field = filterField.field().isBlank()
                        ? fieldPrefix + component.getName()
                        : filterField.field();

                fields.add(field);
                if (value == null || (value instanceof String text && text.isBlank())) {
                    continue;
                }
                String parameterName = "param" + parameters.size();
                conditions.add(field + " " + filterField.operator().getOperator() + " :" + parameterName);
                parameters.put(parameterName, prepareValue(value, filterField.operator()));
            } else if (component.getType().isRecord() && value != null) {
                extract(
                        component.getType(),
                        value,
                        prefix + component.getName() + ".",
                        conditions,
                        parameters,
                        fields
                );
            }
        }
    }

    private static Object getValue(RecordComponent component, Object source) {
        if (source == null) return null;
        try {
            return component.getAccessor().invoke(source);
        } catch (ReflectiveOperationException exception) {
            throw new IllegalStateException(
                    "Erro ao acessar o componente: " + component.getName(),
                    exception
            );
        }
    }

    private static Object prepareValue(Object value, FilterOperator operator) {
        if (operator == FilterOperator.LIKE) {
            return "%" + value + "%";
        }
        return value;
    }
}
