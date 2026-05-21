package com.sofka.erplite.domain.models.order.events;

import com.sofka.erplite.domain.shared.ddd.DomainEvent;
import com.sofka.erplite.domain.models.order.vo.OrderId;
import com.sofka.erplite.domain.shared.vo.CustomerId;
import com.sofka.erplite.domain.shared.vo.Money;

import java.time.Instant;

public record OrderCreated(
    OrderId orderId,
    CustomerId customerId,
    String customerName,
    Money totalAmount,
    Instant timestamp
) implements DomainEvent {}
