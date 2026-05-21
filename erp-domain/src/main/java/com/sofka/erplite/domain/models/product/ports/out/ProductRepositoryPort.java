package com.sofka.erplite.domain.models.product.ports.out;

import com.sofka.erplite.domain.models.product.Product;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductRepositoryPort {
    List<Product> findAll();
    Product save(Product product);
    Optional<Product> findById(UUID id);
    Optional<Product> findBySku(String name);
    void deleteById(UUID id);
}
