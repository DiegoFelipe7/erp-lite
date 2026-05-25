package com.sofka.erplite.infrastructure.adapter.mongo.shared.dto;

public record CatalogItem(
        String id,
        String code,
        String value,
        String description,
        Integer displayOrder,
        CatalogItemMetadata metadata
) {}
