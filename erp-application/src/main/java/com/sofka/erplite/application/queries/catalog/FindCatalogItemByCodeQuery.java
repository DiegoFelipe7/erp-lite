package com.sofka.erplite.application.queries.catalog;

import com.sofka.erplite.application.queries.catalog.records.FindCatalogItemByCodeQueryRecord;
import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.interfaces.IQueryHandler;
import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.shared.repository.CatalogRepositoryPort;
import com.sofka.erplite.domain.views.ItemsView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindCatalogItemByCodeQuery implements IQueryHandler<FindCatalogItemByCodeQueryRecord, ItemsView> {
    private final CatalogRepositoryPort catalogRepositoryPort;

    @Override
    public ItemsView handle(FindCatalogItemByCodeQueryRecord query) {
        CatalogType catalogType = CatalogType.valueOf(query.type());
        return catalogRepositoryPort.findItemByTypeAndCode(catalogType, query.code())
                .orElseThrow(() -> new RuntimeException("No se encontró un item con el tipo: " + query.type() + " y código: " + query.code()));
    }

    @Override
    public Class<FindCatalogItemByCodeQueryRecord> getQueryType() {
        return FindCatalogItemByCodeQueryRecord.class;
    }
}
