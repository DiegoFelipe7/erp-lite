package com.sofka.erplite.infrastructure.mongo.productincatalog;

import com.sofka.erplite.domain.shared.repository.ProductCatalogRepositoryPort;
import com.sofka.erplite.domain.views.ProductView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Slf4j
@RequiredArgsConstructor
public class ProductCatalogRepositoryAdapter implements ProductCatalogRepositoryPort {
    private final ProductCatalogMapper productCatalogMapper;
    private final ProductInCatalogRepository productInCatalogRepository;
    @Override
    public Optional<ProductView> findById(String id) {
        return productInCatalogRepository.findById(id)
                .map(productCatalogMapper::toView);
    }

    @Override
    public Optional<ProductView> findBySku(String sku) {
        return productInCatalogRepository.findBySku(sku)
                .map(productCatalogMapper::toView);
    }

    @Override
    public List<ProductView> findByText(String text) {
        return productInCatalogRepository.findByTextAndActive(text).stream()
                .map(productCatalogMapper::toView)
                .toList();
    }

    @Override
    public List<ProductView> findByCategory(String category) {
        return productInCatalogRepository.findByCategoryIdAndActiveTrue(category).stream()
                .map(productCatalogMapper::toView)
                .toList();
    }

    @Override
    public List<ProductView> findActive() {
        return productInCatalogRepository.findByActiveTrueOrderByIdAsc().stream()
                .map(productCatalogMapper::toView)
                .toList();
    }
}