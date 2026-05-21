package com.sofka.erplite.infrastructure.mongo.catalog;

import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.shared.repository.CatalogRepositoryPort;
import com.sofka.erplite.domain.views.CatalogView;
import com.sofka.erplite.domain.views.ItemsView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Slf4j
@RequiredArgsConstructor
public class CatalogRepositoryAdapter implements CatalogRepositoryPort {
        private final CatalogMapper catalogMapper;
        private final CatalogRepository catalogRepository;

    @Override
    public Optional<CatalogView> findByType(CatalogType type) {
        return catalogRepository.findByCatalogType(type)
                .map(catalogMapper::toView);
    }

    @Override
    public List<ItemsView> findItemsByType(CatalogType type) {
        return catalogRepository.findByCatalogType(type)
                .map(doc -> doc.getItems().stream()
                        .map(catalogMapper::toItemView)
                        .toList())
                .orElse(List.of());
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