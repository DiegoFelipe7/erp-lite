package com.sofka.erplite.infrastructure.adapter.rabbit.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;

@Builder
public record ProductCreatedMessage(
        String productId,
        String sku,
        String name,
        BigDecimal price,
        String currency,
        Instant timestamp,
        String description,
        Integer stock,
        String categoryId,
        String imageUrl,
        boolean active
) {
}