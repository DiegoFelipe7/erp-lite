package com.sofka.erplite.domain.views;

import com.sofka.erplite.domain.shared.enums.CatalogType;

import java.time.Instant;
import java.util.List;

public record CatalogView(
        boolean active,
        String name,
        String description,
        CatalogType type,
        Instant createdAt,
        Instant updatedAt,
        List<ItemsView> items
) {
}