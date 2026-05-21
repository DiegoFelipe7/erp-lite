package com.sofka.erplite.application.queries.product.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ProductView;

public record FindProductBySkuQueryRecord(String sku) implements IQuery<ProductView> {
}
