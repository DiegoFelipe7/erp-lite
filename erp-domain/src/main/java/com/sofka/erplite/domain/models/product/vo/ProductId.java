package com.sofka.erplite.domain.models.product.vo;

import com.sofka.erplite.domain.shared.helper.Preconditions;

import java.util.UUID;

public record ProductId(UUID value) {

    public ProductId {
        Preconditions.requireNonNullArgument(value, "ProductId value cannot be null");
    }

    public static ProductId of(UUID value) {
        return new ProductId(value);
    }

    public static ProductId generate() {
        return new ProductId(UUID.randomUUID());
    }
}