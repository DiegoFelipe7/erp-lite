package com.sofka.erplite.domain.shared.repository;

import com.sofka.erplite.domain.views.ProductView;

import java.util.List;
import java.util.Optional;

public interface ProductCatalogRepositoryPort {

    Optional<ProductView> findById(String id);
    Optional<ProductView> findBySku(String sku);
    List<ProductView> findByText(String text);
    List<ProductView> findByCategory(String category);
    List<ProductView> findActive();
}
