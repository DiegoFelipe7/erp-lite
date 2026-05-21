package com.sofka.erplite.application.queries.product.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ProductView;
import java.util.List;

public record FindProductByTextQueryRecord(String text) implements IQuery<List<ProductView>> {}
