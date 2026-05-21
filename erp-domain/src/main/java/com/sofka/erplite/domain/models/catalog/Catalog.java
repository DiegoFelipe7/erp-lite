package com.sofka.erplite.domain.models.catalog;

import com.sofka.erplite.domain.shared.ddd.AggregateRoot;
import com.sofka.erplite.domain.shared.enums.CatalogType;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Getter
@ToString
@EqualsAndHashCode(callSuper = true)
public class Catalog extends AggregateRoot<String> {
    private final CatalogType type;
    private final String name;
    private final String description;
    private final List<CatalogItem> items;
    private final boolean isActive;

    public Catalog(
            String id,
            CatalogType type,
            String name,
            String description,
            List<CatalogItem> items,
            boolean isActive
    ) {
        super(id);
        this.type = Objects.requireNonNull(type, "Catalog type cannot be null");
        this.name = Objects.requireNonNull(name, "Catalog name cannot be null");
        this.description = description;
        this.items = items;
        this.isActive = isActive;
    }

    public Optional<CatalogItem> getItemById(String itemId) {
        return items.stream()
                .filter(item -> item.getCode().equals(itemId))
                .findFirst();
    }

    public boolean containsItem(String code) {
        return items.stream()
                .anyMatch(item -> item.getCode().equals(code));
    }

    public List<CatalogItem> getActiveItems() {
        return items.stream()
                .filter(CatalogItem::isActive)
                .toList();
    }

    public List<CatalogItem> findAllItems() {
        return Collections.unmodifiableList(items);
    }


}
