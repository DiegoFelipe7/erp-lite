package com.sofka.erplite.application.queries.product;

import com.sofka.erplite.application.queries.product.records.FindProductByTextQueryRecord;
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
public class FindProductByTextQuery implements IQueryHandler<FindProductByTextQueryRecord, List<ProductView>> {
    private final ProductCatalogRepositoryPort productCatalogRepositoryPort;

    @Override
    public List<ProductView> handle(FindProductByTextQueryRecord query) {
        return productCatalogRepositoryPort.findByText(query.text());
    }

    @Override
    public Class<FindProductByTextQueryRecord> getQueryType() {
        return FindProductByTextQueryRecord.class;
    }
}
