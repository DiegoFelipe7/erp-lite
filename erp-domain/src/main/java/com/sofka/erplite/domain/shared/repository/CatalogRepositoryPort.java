package com.sofka.erplite.domain.shared.repository;

import com.sofka.erplite.domain.shared.enums.CatalogType;
import com.sofka.erplite.domain.views.CatalogView;
import com.sofka.erplite.domain.views.ItemsView;

import java.util.List;
import java.util.Optional;

public interface CatalogRepositoryPort {
    Optional<CatalogView> findByType(CatalogType type);

    List<ItemsView> findItemsByType(CatalogType type);

    Optional<ItemsView> findItemByTypeAndCode(CatalogType type, String code);
}
