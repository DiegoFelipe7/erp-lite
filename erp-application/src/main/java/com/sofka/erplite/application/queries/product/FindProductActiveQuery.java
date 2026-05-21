package com.sofka.erplite.application.queries.product;

import com.sofka.erplite.application.queries.product.records.FindProductActiveQueryRecord;
import com.sofka.erplite.domain.interfaces.IQueryHandler;
import com.sofka.erplite.domain.shared.repository.ProductCatalogRepositoryPort;
import com.sofka.erplite.domain.views.ProductView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindProductActiveQuery implements IQueryHandler<FindProductActiveQueryRecord, List<ProductView>> {
    private final ProductCatalogRepositoryPort productCatalogRepositoryPort;

    @Override
    public List<ProductView> handle(FindProductActiveQueryRecord query) {
        return productCatalogRepositoryPort.findActive();
    }

    @Override
    public Class<FindProductActiveQueryRecord> getQueryType() {
        return FindProductActiveQueryRecord.class;
    }
}
