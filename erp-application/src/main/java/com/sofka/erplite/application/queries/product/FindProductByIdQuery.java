package com.sofka.erplite.application.queries.product;

import com.sofka.erplite.application.queries.product.records.FindProductByIdQueryRecord;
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
public class FindProductByIdQuery implements IQueryHandler<FindProductByIdQueryRecord, ProductView> {
    private final ProductCatalogRepositoryPort productCatalogRepositoryPort;

    @Override
    public ProductView handle(FindProductByIdQueryRecord query) {
        return productCatalogRepositoryPort.findById(query.id())
                .orElseThrow(() -> new NoSuchElementException("No se encontró producto con id: " + query.id()));
    }

    @Override
    public Class<FindProductByIdQueryRecord> getQueryType() {
        return FindProductByIdQueryRecord.class;
    }
}
