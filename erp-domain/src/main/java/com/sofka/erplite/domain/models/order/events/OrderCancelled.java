package com.sofka.erplite.domain.models.order.events;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.models.order.vo.OrderId;

import java.time.Instant;

public record OrderCancelled(
    OrderId orderId,
    String reason,
    Instant timestamp
) implements DomainEvent {}
