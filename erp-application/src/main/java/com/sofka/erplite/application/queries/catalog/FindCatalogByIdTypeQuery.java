package com.sofka.erplite.application.queries.catalog;

import com.sofka.erplite.application.queries.catalog.records.FindCatalogByIdTypeQueryRecord;
import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.interfaces.IQueryHandler;
import com.sofka.erplite.domain.shared.repository.CatalogRepositoryPort;
import com.sofka.erplite.domain.views.CatalogView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;


@Component
@RequiredArgsConstructor
@Slf4j
public class FindCatalogByIdTypeQuery implements IQueryHandler<FindCatalogByIdTypeQueryRecord, CatalogView> {
    private final CatalogRepositoryPort catalogRepositoryPort;

    @Override
    public CatalogView handle(FindCatalogByIdTypeQueryRecord query) {
        CatalogType type = CatalogType.valueOf(query.type());
        return catalogRepositoryPort.findByType(type)
                .orElseThrow(() -> new NoSuchElementException("No se encontró un catálogo con el tipo: " + query.type()));
    }

    @Override
    public Class<FindCatalogByIdTypeQueryRecord> getQueryType() {
        return FindCatalogByIdTypeQueryRecord.class;
    }
}
