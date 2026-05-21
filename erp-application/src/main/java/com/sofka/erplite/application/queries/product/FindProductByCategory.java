package com.sofka.erplite.application.queries.product;

import com.sofka.erplite.application.queries.product.records.FindProductByCategoryQueryRecord;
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
public class FindProductByCategory implements IQueryHandler<FindProductByCategoryQueryRecord, List<ProductView>> {
    private final ProductCatalogRepositoryPort productCatalogRepositoryPort;

    @Override
    public List<ProductView> handle(FindProductByCategoryQueryRecord query) {
        return productCatalogRepositoryPort.findByCategory(query.category());
    }

    @Override
    public Class<FindProductByCategoryQueryRecord> getQueryType() {
        return FindProductByCategoryQueryRecord.class;
    }
}
