package com.sofka.erplite.application.queries.catalog.records;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.views.ItemsView;
import lombok.Builder;

import java.util.List;
@Builder
public record FindCatalogItemsByTypeQueryRecord(String type) implements IQuery<List<ItemsView>> {
}
