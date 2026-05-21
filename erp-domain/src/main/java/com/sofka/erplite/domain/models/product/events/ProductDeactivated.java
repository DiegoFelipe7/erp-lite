package com.sofka.erplite.domain.models.product.events;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.models.product.vo.ProductId;

import java.time.Instant;

public record ProductDeactivated(
        ProductId productId,
        Instant timestamp
) implements DomainEvent {}