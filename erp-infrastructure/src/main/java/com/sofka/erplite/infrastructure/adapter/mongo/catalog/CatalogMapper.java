package com.sofka.erplite.infrastructure.adapter.mongo.catalog;

import com.sofka.erplite.domain.views.CatalogView;
import com.sofka.erplite.domain.views.ItemsView;
import com.sofka.erplite.infrastructure.adapter.mongo.shared.dto.CatalogItem;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface CatalogMapper {

    @Mapping(source = "catalogType", target = "type")
    CatalogView toView(CatalogDocument document);

    ItemsView toItemView(CatalogItem item);
}