package com.sofka.erplite.infrastructure.adapter.mongo.productincatalog;

import com.sofka.erplite.domain.shared.ports.ProductCatalogRepositoryPort;
import com.sofka.erplite.domain.views.ProductView;
import com.sofka.erplite.infrastructure.adapter.redis.CacheService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import static com.sofka.erplite.common.constants.CacheConstants.*;

@Repository
@Slf4j
@RequiredArgsConstructor
public class ProductCatalogRepositoryAdapter implements ProductCatalogRepositoryPort {
    private final ProductCatalogMapper productCatalogMapper;
    private final ProductInCatalogRepository productInCatalogRepository;
    private final CacheService cacheService;

    private static final Duration TTL = Duration.ofHours(1);

    @Override
    public Optional<ProductView> findById(String id) {
        String cacheKey = CACHE_PRODUCTS_BY_ID + ":" + id;

        return cacheService.getOrFetch(
                cacheKey,
                () -> productInCatalogRepository.findById(id).map(productCatalogMapper::toView),
                TTL
        );
    }

    @Override
    public Optional<ProductView> findBySku(String sku) {
        String cacheKey = CACHE_PRODUCTS_BY_SKU + ":" + sku;

        return cacheService.getOrFetch(
                cacheKey,
                () -> productInCatalogRepository.findBySku(sku).map(productCatalogMapper::toView),
                TTL
        );
    }

    @Override
    public List<ProductView> findByText(String text) {
        return productInCatalogRepository.findByTextAndActive(text).stream()
                .map(productCatalogMapper::toView)
                .toList();
    }

    @Override
    public List<ProductView> findByCategory(String category) {
        String cacheKey = CACHE_PRODUCTS_BY_CATEGORY + ":" + category;

        return cacheService.getOrFetchList(
                cacheKey,
                () -> productInCatalogRepository.findByCategoryIdAndActiveTrue(category).stream()
                        .map(productCatalogMapper::toView)
                        .toList(),
                TTL
        );
    }

    @Override
    public List<ProductView> findActive() {
        return cacheService.getOrFetchList(
                CACHE_PRODUCTS_ACTIVE,
                () -> productInCatalogRepository.findByActiveTrueOrderByIdAsc().stream()
                        .map(productCatalogMapper::toView)
                        .toList(),
                TTL
        );
    }
}