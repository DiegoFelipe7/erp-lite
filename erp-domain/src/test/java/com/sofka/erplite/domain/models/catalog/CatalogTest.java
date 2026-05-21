package com.sofka.erplite.domain.models.catalog;

import com.sofka.erplite.domain.shared.enums.CatalogType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CatalogTest {

    private Catalog catalog;

    @BeforeEach
    void setUp() {
        List<CatalogItem> items = List.of(
                new CatalogItem("ITEM001", "Item 1", "1110", "true", 10, Map.of()),
                new CatalogItem("ITEM002", "Item 2", "1111", "false", 10, Map.of()),
                new CatalogItem("ITEM003", "Item 3", "1112", "true", 10, Map.of())
        );

        catalog = new Catalog(
                "CAT001",
                CatalogType.CURRENCIES,
                "Product Catalog",
                "Catalog that groups product items",
                items,
                true
        );
    }

    @Test
    void should_return_item_when_code_exists_in_catalog() {

        var item = catalog.getItemById("1110");

        assertTrue(item.isPresent());
        assertEquals("1110", item.get().getCode());
        assertEquals("Item 1", item.get().getName());
    }

    @Test
    void should_return_true_when_item_exists_in_catalog() {

        var exists = catalog.containsItem("1111");

        assertTrue(exists);
    }

    @Test
    void should_return_all_active_items_from_catalog() {

        var activeItems = catalog.getActiveItems();

        assertEquals(3, activeItems.size());
    }

    @Test
    void should_return_all_items_regardless_of_status() {

        var allItems = catalog.findAllItems();

        assertEquals(3, allItems.size());
    }
}