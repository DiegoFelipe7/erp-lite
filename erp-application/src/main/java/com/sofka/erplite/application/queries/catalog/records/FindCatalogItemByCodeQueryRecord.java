package com.sofka.erplite.application.queries.catalog.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ItemsView;
import lombok.Builder;

@Builder
public record FindCatalogItemByCodeQueryRecord(String type, String code) implements IQuery<ItemsView> {}
