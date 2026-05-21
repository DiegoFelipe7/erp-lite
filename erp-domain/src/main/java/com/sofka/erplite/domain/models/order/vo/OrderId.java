package com.sofka.erplite.domain.models.order.vo;

import com.sofka.erplite.domain.shared.helper.Preconditions;

import java.util.UUID;

public record OrderId(UUID value) {
    public OrderId {
        Preconditions.requireNonNullArgument(value, "OrderId value cannot be null");
    }
    public static OrderId of(UUID value) {
        return new OrderId(value);
    }
    public static OrderId generate() {
        return new OrderId(UUID.randomUUID());
    }
}
