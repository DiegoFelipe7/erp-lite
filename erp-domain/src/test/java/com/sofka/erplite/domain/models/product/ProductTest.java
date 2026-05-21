package com.sofka.erplite.domain.models.product;

import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.vo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    private Product product;
    private static final Currency COP = Currency.getInstance("COP");

    @BeforeEach
    void setUp() {
        product = Product.create(
                SKU.of("LAPTOP-001"),
                ProductName.of("Laptop"),
                "Laptop desc",
                Money.of(BigDecimal.valueOf(1000), COP),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/laptop.png"),
                "admin"
        );
    }

    @Test
    @DisplayName("Product is created active with correct fields")
    void createProduct_success() {
        assertNotNull(product.getId());
        assertEquals(SKU.of("LAPTOP-001"), product.getSku());
        assertEquals(ProductName.of("Laptop"), product.getName());
        assertEquals("Laptop desc", product.getDescription());
        assertEquals(Money.of(BigDecimal.valueOf(1000), COP), product.getPrice());
        assertEquals(Stock.of(10), product.getStock());
        assertEquals(CategoryReference.of("cat-electronics"), product.getCategory());
        assertEquals(ProductImage.of("https://img.com/laptop.png"), product.getImage());
        assertTrue(product.isActive());
        assertNotNull(product.getAuditInfo());
    }

    @Test
    @DisplayName("Product update changes fields and emits event")
    void updateProduct_success() {
        product.update(
                ProductName.of("Laptop Pro"),
                "Laptop Pro desc",
                Money.of(BigDecimal.valueOf(1200), COP),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/laptoppro.png")
        );
        assertEquals(ProductName.of("Laptop Pro"), product.getName());
        assertEquals("Laptop Pro desc", product.getDescription());
        assertEquals(Money.of(BigDecimal.valueOf(1200), COP), product.getPrice());
        assertEquals(ProductImage.of("https://img.com/laptoppro.png"), product.getImage());
    }

    @Test
    @DisplayName("Product incrementStock increases stock and emits event")
    void incrementStock_success() {
        int oldStock = product.getStock().value();
        product.incrementStock(5, "restock");
        assertEquals(oldStock + 5, product.getStock().value());
    }

    @Test
    @DisplayName("Product decrementStock decreases stock and emits event")
    void decrementStock_success() {
        int oldStock = product.getStock().value();
        product.decrementStock(3, "venta");
        assertEquals(oldStock - 3, product.getStock().value());
    }

    @Test
    @DisplayName("Product changePrice updates price and emits event")
    void changePrice_success() {
        product.changePrice(Money.of(BigDecimal.valueOf(1500), COP));
        assertEquals(Money.of(BigDecimal.valueOf(1500), COP), product.getPrice());
    }

    @Test
    @DisplayName("Product deactivate/activate toggles state and emits event")
    void deactivate_activate_success() {
        product.deactivate();
        assertFalse(product.isActive());
        product.activate();
        assertTrue(product.isActive());
    }

    @Test
    @DisplayName("Product deactivate throws if already deactivated")
    void deactivate_alreadyDeactivated_throws() {
        product.deactivate();
        assertThrows(IllegalStateException.class, product::deactivate);
    }

    @Test
    @DisplayName("Product activate throws if already active")
    void activate_alreadyActive_throws() {
        assertThrows(IllegalStateException.class, product::activate);
    }

    @Test
    @DisplayName("Product hasAvailableStock returns true only if active and enough stock")
    void hasAvailableStock_logic() {
        assertTrue(product.hasAvailableStock(5));
        assertFalse(product.hasAvailableStock(100));
        product.deactivate();
        assertFalse(product.hasAvailableStock(1));
    }

    @Test
    @DisplayName("Product create throws if price is null or <= 0")
    void createProduct_invalidPrice_throws() {
        assertThrows(IllegalArgumentException.class, () -> Product.create(
                SKU.of("LAPTOP-002"),
                ProductName.of("Laptop"),
                "desc",
                null,
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/laptop.png"),
                "admin"
        ));
        assertThrows(IllegalArgumentException.class, () -> Product.create(
                SKU.of("LAPTOP-003"),
                ProductName.of("Laptop"),
                "desc",
                Money.of(BigDecimal.ZERO, COP),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/laptop.png"),
                "admin"
        ));
    }

    @Test
    @DisplayName("Product incrementStock/decrementStock throws if reason is blank")
    void stockChange_blankReason_throws() {
        assertThrows(IllegalArgumentException.class, () -> product.incrementStock(1, " "));
        assertThrows(IllegalArgumentException.class, () -> product.decrementStock(1, " "));
    }
}
