package com.sofka.erplite.domain.models.product.events;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.models.product.vo.ProductId;
import com.sofka.erplite.domain.models.product.vo.ProductName;
import com.sofka.erplite.domain.models.product.vo.SKU;
import com.sofka.erplite.domain.shared.vo.Money;

import java.time.Instant;

public record ProductCreated(
        ProductId productId,
        SKU sku,
        ProductName name,
        Money price,
        Instant timestamp
) implements DomainEvent {}
