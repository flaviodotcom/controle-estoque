package com.github.estoque.repository;

import com.github.estoque.dto.filters.VendaFilter;
import com.github.estoque.dto.pagination.PageRequest;
import com.github.estoque.dto.pagination.QueryFilter;
import com.github.estoque.entity.VendaEntity;
import com.github.estoque.util.QueryUtils;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class VendaRepository implements PanacheRepository<VendaEntity> {

    public PanacheQuery<VendaEntity> findByFilters(VendaFilter filters, PageRequest pageRequest) {
        QueryFilter query = QueryUtils.build(
                filters,
                pageRequest.sortBy(),
                pageRequest.sort().name()
        );
        return find(query.query(), query.parameters());
    }
}
