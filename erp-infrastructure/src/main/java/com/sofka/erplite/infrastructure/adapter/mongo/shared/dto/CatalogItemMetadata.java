package com.sofka.erplite.infrastructure.adapter.mongo.shared.dto;

import java.math.BigDecimal;
import java.util.List;

public record CatalogItemMetadata(
        String icon,
        String color,
        List<String> nextStatuses,
        BigDecimal fee
) {}