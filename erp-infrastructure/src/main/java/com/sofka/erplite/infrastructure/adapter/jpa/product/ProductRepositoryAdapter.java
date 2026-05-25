package com.sofka.erplite.infrastructure.adapter.jpa.product;

import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.ports.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class ProductRepositoryAdapter implements ProductRepositoryPort {
    private final ProductRepository repository;
    private final ProductMapper mapper;

    @Override
    public List<Product> findAll() {
        return repository.findAll().stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Product save(Product product) {
        ProductEntity entity = mapper.toEntity(product);

        ProductEntity savedEntity = repository.save(entity);

        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Product> findById(UUID id) {
        return repository.findById(id)
                .map(mapper::toDomain);

    }

    @Override
    public Optional<Product> findBySku(String sku) {
        return repository.findBySku(sku)
                .map(mapper::toDomain);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }


}