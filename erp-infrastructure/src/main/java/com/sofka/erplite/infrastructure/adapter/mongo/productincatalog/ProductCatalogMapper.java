package com.sofka.erplite.infrastructure.adapter.mongo.productincatalog;

import com.sofka.erplite.domain.views.ProductView;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface ProductCatalogMapper {

    @Mapping(source = "currency", target = "money")
    ProductView toView(ProductInCatalogDocument document);
}