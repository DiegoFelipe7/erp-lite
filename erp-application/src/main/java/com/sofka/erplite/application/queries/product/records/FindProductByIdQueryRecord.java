package com.sofka.erplite.application.queries.product.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ProductView;

public record FindProductByIdQueryRecord(String id) implements IQuery<ProductView> {}
