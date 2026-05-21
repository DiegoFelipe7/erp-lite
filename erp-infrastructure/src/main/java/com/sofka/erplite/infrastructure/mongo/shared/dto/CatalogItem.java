package com.sofka.erplite.infrastructure.mongo.shared.dto;

public record CatalogItem(
        String id,
        String code,
        String value,
        String description,
        Integer displayOrder,
        CatalogItemMetadata metadata
) {}
