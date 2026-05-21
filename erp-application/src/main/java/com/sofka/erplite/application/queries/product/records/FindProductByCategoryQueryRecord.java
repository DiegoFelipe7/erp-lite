package com.sofka.erplite.application.queries.product.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ProductView;
import java.util.List;

public record FindProductByCategoryQueryRecord(String category) implements IQuery<List<ProductView>> {}
