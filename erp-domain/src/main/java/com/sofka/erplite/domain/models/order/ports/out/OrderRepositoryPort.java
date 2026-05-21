package com.sofka.erplite.domain.models.order.ports.out;

import com.sofka.erplite.domain.models.order.Order;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderRepositoryPort {
    List<Order> findAll();

    Order save(Order order);

    Optional<Order> findById(UUID id);

    void deleteById(UUID id);
}
