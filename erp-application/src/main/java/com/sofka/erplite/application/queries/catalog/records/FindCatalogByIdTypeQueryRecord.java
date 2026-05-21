package com.sofka.erplite.application.queries.catalog.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.CatalogView;
import lombok.Builder;

@Builder
public record FindCatalogByIdTypeQueryRecord(String type) implements IQuery<CatalogView> {}
