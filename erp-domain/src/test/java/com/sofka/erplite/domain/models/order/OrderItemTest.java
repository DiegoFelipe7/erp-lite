package com.sofka.erplite.domain.models.order;

import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.vo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {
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
    @DisplayName("OrderItem.from creates valid item with correct subtotal")
    void from_createsValidOrderItem() {
        OrderItem item = OrderItem.from(product, Quantity.of(2));
        assertEquals(product.getId(), item.getProductReference());
        assertEquals(product.getName().value(), item.getProductName());
        assertEquals(2, item.getQuantity().value());
        assertEquals(product.getPrice(), item.getUnitPrice());
        assertEquals(product.getPrice().multiply(2), item.getSubtotal());
    }

    @Test
    @DisplayName("OrderItem.from throws if product is inactive")
    void from_inactiveProduct_throws() {
        product.deactivate();
        assertThrows(IllegalArgumentException.class, () -> OrderItem.from(product, Quantity.of(1)));
    }

    @Test
    @DisplayName("OrderItem.from throws if insufficient stock")
    void from_insufficientStock_throws() {
        assertThrows(IllegalArgumentException.class, () -> OrderItem.from(product, Quantity.of(100)));
    }

    @Test
    @DisplayName("OrderItem.from throws if product is null")
    void from_nullProduct_throws() {
        assertThrows(NullPointerException.class, () -> OrderItem.from(null, Quantity.of(1)));
    }

    @Test
    @DisplayName("OrderItem.from throws if quantity is null")
    void from_nullQuantity_throws() {
        assertThrows(NullPointerException.class, () -> OrderItem.from(product, null));
    }

    @Test
    @DisplayName("calculateSubtotal returns correct value")
    void calculateSubtotal_returnsCorrectValue() {
        OrderItem item = OrderItem.from(product, Quantity.of(3));
        assertEquals(product.getPrice().multiply(3), item.calculateSubtotal());
    }
}
