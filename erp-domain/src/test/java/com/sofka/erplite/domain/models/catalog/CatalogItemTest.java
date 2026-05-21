package com.sofka.erplite.domain.models.catalog;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class CatalogItemTest {

    private CatalogItem catalogItem;

    @BeforeEach
    void setUp() {
        catalogItem = new CatalogItem(
                "item-001",
                "Electronics",
                "ELEC",
                "Electronic products category",
                1,
                Map.of("color", "blue", "featured", true)
        );
    }


    @Test
    @DisplayName("turnOffStatus should set isActive to false")
    void turnOffStatus_shouldDeactivateItem() {
        assertTrue(catalogItem.isActive(), "Item should be active after creation");

        catalogItem.turnOffStatus();

        assertFalse(catalogItem.isActive(), "Item should be inactive after turnOffStatus");
    }

    @Test
    @DisplayName("turnOffStatus on already inactive item should remain inactive")
    void turnOffStatus_idempotent() {
        catalogItem.turnOffStatus();
        catalogItem.turnOffStatus();

        assertFalse(catalogItem.isActive());
    }

    @Test
    @DisplayName("turnOnStatus should set isActive to true")
    void turnOnStatus_shouldActivateItem() {
        catalogItem.turnOffStatus();
        assertFalse(catalogItem.isActive());

        catalogItem.turnOnStatus();

        assertTrue(catalogItem.isActive(), "Item should be active after turnOnStatus");
    }

    @Test
    @DisplayName("turnOnStatus on already active item should remain active")
    void turnOnStatus_idempotent() {
        catalogItem.turnOnStatus();
        catalogItem.turnOnStatus();

        assertTrue(catalogItem.isActive());
    }

    @Test
    @DisplayName("getMetaData should throw IllegalArgumentException for unknown key")
    void getMetaData_unknownKey_shouldThrow() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> catalogItem.getMetaData("nonExistentKey")
        );
        assertTrue(exception.getMessage().contains("nonExistentKey"),
                "Exception message should contain the missing key");
    }

    @Test
    @DisplayName("getMetaData should throw for null metadata key")
    void getMetaData_nullKey_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> catalogItem.getMetaData(null));
    }


    @Test
    @DisplayName("hasMetadata should return true for existing key")
    void hasMetadata_existingKey_shouldReturnTrue() {
        assertTrue(catalogItem.hasMetadata("color"));
        assertTrue(catalogItem.hasMetadata("featured"));
    }

    @Test
    @DisplayName("hasMetadata should return false for missing key")
    void hasMetadata_missingKey_shouldReturnFalse() {
        assertFalse(catalogItem.hasMetadata("nonExistentKey"));
    }

    @Test
    @DisplayName("hasMetadata should return false when metadata is empty")
    void hasMetadata_emptyMetadata_shouldReturnFalse() {
        CatalogItem itemWithoutMeta = new CatalogItem(
                "item-002", "Clothing", "CLOTH", "Clothing category", 2, null
        );
        assertFalse(itemWithoutMeta.hasMetadata("color"));
    }


    @Test
    @DisplayName("CatalogItem should be active by default after creation")
    void constructor_shouldBeActiveByDefault() {
        assertTrue(catalogItem.isActive());
    }

    @Test
    @DisplayName("CatalogItem with null metadata should have empty metadata map")
    void constructor_nullMetadata_shouldDefaultToEmptyMap() {
        CatalogItem item = new CatalogItem("id", "Name", "CODE", "desc", 0, null);
        assertNotNull(item.getMetadata());
        assertTrue(item.getMetadata().isEmpty());
    }

    @Test
    @DisplayName("CatalogItem should throw when code is blank")
    void constructor_blankCode_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () ->
                new CatalogItem("id", "Name", "  ", "desc", 0, null)
        );
    }
}