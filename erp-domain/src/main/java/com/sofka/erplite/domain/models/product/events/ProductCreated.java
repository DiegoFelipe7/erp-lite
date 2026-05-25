package com.sofka.erplite.domain.models.product.events;

import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.shared.vo.Money;

import java.time.Instant;

public record ProductCreated(
        ProductId productId,
        SKU sku,
        ProductName name,
        Money price,
        Instant timestamp,
        String description,
        Stock stock,
        CategoryReference category,
        ProductImage image,
        boolean active
) implements DomainEvent {
}