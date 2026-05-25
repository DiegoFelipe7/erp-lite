package com.sofka.erplite.infrastructure.adapter.jpa.orderproduct;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface OrderProductRepository extends JpaRepository<OrderProductEntity, UUID> {
}