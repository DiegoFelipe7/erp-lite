package com.sofka.erplite.domain.models.catalog;

import com.sofka.erplite.domain.shared.ddd.Entity;
import com.sofka.erplite.domain.shared.helper.Preconditions;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.Map;
import java.util.Objects;

@Getter
@ToString
@EqualsAndHashCode(callSuper = true)
public class CatalogItem extends Entity<String> {
    private final String id;
    private final String name;
    private final String code;
    private final String description;
    private final int displayOrder;
    private final Map<String, Object> metadata;
    private boolean isActive;


    public CatalogItem(
            String id,
            String name,
            String code,
            String description,
            int displayOrder,
            Map<String, Object> metadata
    ) {
        super(id);
        this.id = id;
        this.name = name;
        this.code = Preconditions.requireNonBlankArgument(code, "Catalog item code cannot be null or blank");
        this.description = description;
        this.displayOrder = displayOrder;
        this.metadata = metadata != null ? Map.copyOf(metadata) : Map.of();
        this.isActive = true;
    }

    public void turnOffStatus() {
        this.isActive = false;
    }

    public void turnOnStatus() {
        this.isActive = true;
    }

    public Objects getMetaData(String key) {
        if (metadata == null || !metadata.containsKey(key)) {
            throw new IllegalArgumentException("Metadata key '" + key + "' not found for catalog item with id: " + id);
        }
        return (Objects) metadata.get(key);
    }

    public boolean hasMetadata(String key) {
        return metadata != null && metadata.containsKey(key);
    }


}
