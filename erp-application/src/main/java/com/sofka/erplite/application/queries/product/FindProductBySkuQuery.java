package com.sofka.erplite.application.queries.product;

import com.sofka.erplite.application.queries.product.records.FindProductBySkuQueryRecord;
import com.sofka.erplite.domain.interfaces.IQueryHandler;
import com.sofka.erplite.domain.shared.repository.ProductCatalogRepositoryPort;
import com.sofka.erplite.domain.views.ProductView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.NoSuchElementException;

@Component
@RequiredArgsConstructor
@Slf4j
public class FindProductBySkuQuery implements IQueryHandler<FindProductBySkuQueryRecord, ProductView> {
    private final ProductCatalogRepositoryPort productCatalogRepositoryPort;

    @Override
    public ProductView handle(FindProductBySkuQueryRecord query) {
        return productCatalogRepositoryPort.findBySku(query.sku())
                .orElseThrow(() -> new NoSuchElementException("No se encontró producto con sku: " + query.sku()));
    }

    @Override
    public Class<FindProductBySkuQueryRecord> getQueryType() {
        return FindProductBySkuQueryRecord.class;
    }
}
