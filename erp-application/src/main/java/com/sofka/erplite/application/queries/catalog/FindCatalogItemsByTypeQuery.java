package com.sofka.erplite.application.queries.catalog;

import com.sofka.erplite.application.queries.catalog.records.FindCatalogItemsByTypeQueryRecord;
import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.interfaces.IQueryHandler;
import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.shared.repository.CatalogRepositoryPort;
import com.sofka.erplite.domain.views.ItemsView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindCatalogItemsByTypeQuery implements IQueryHandler<FindCatalogItemsByTypeQueryRecord, List<ItemsView>> {
    private final CatalogRepositoryPort catalogRepositoryPort;

    @Override
    public List<ItemsView> handle(FindCatalogItemsByTypeQueryRecord query) {
        CatalogType type = CatalogType.valueOf(query.type());
        return catalogRepositoryPort.findItemsByType(type);
    }

    @Override
    public Class<FindCatalogItemsByTypeQueryRecord> getQueryType() {
        return FindCatalogItemsByTypeQueryRecord.class;
    }
}
