package com.sofka.erplite.domain.models.product.events;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.models.product.vo.ProductId;

import java.time.Instant;

public record StockChanged(
        ProductId productId,
        Integer oldStock,
        Integer newStock,
        String reason,
        Instant timestamp
) implements DomainEvent {}