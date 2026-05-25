package com.sofka.erplite.infrastructure.adapter.mongo.catalog;

import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.shared.ports.CatalogRepositoryPort;
import com.sofka.erplite.domain.views.CatalogView;
import com.sofka.erplite.domain.views.ItemsView;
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
public class CatalogRepositoryAdapter implements CatalogRepositoryPort {
    private final CatalogMapper catalogMapper;
    private final CatalogRepository catalogRepository;
    private final CacheService cacheService;

    private static final Duration TTL = Duration.ofHours(24);

    @Override
    public Optional<CatalogView> findByType(CatalogType type) {
        String cacheKey = CACHE_CATALOGS_BY_TYPE + ":" + type;

        return cacheService.getOrFetch(
                cacheKey,
                () -> catalogRepository.findByCatalogType(type).map(catalogMapper::toView),
                TTL
        );
    }

    @Override
    public List<ItemsView> findItemsByType(CatalogType type) {
        String cacheKey = CACHE_CATALOGS_ITEMS + ":" + type;

        return cacheService.getOrFetchList(
                cacheKey,
                () -> catalogRepository.findByCatalogType(type)
                        .map(doc -> doc.getItems().stream()
                                .map(catalogMapper::toItemView)
                                .toList())
                        .orElse(List.of()),
                TTL
        );
    }

    @Override
    public Optional<ItemsView> findItemByTypeAndCode(CatalogType type, String code) {
        return catalogRepository.findByCatalogType(type)
                .flatMap(doc -> doc.getItems().stream()
                        .filter(item -> item.code().equalsIgnoreCase(code))
                        .findFirst()
                        .map(catalogMapper::toItemView));
    }
}