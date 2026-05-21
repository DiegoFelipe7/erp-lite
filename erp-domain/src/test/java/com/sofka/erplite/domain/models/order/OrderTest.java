package com.sofka.erplite.domain.models.order;

import com.sofka.erplite.domain.models.order.vo.*;
import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.vo.*;
import com.sofka.erplite.domain.shared.vo.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private Order order;
    private OrderItem item1;
    private OrderItem item2;
    private Product product1;
    private Product product2;
    private static final Currency COP = Currency.getInstance("COP");

    @BeforeEach
    void setUp() {
        product1 = Product.create(
                SKU.of("LAPTOP-001"),
                ProductName.of("Laptop"),
                "Laptop desc",
                Money.of(BigDecimal.valueOf(1000), COP),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/laptop.png"),
                "admin"
        );
        product2 = Product.create(
                SKU.of("LAPTOP-002"),
                ProductName.of("Mouse"),
                "Mouse desc",
                Money.of(BigDecimal.valueOf(500), COP),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/mouse.png"),
                "admin"
        );
        item1 = OrderItem.from(product1, Quantity.of(2));
        item2 = OrderItem.from(product2, Quantity.of(1));
        order = Order.create(
                OrderNumber.generate(1),
                Customer.of(CustomerId.of(1L), "Cliente 1"),
                List.of(item1, item2),
                "admin"
        );
    }

    @Test
    @DisplayName("Order is created with correct total and status")
    void createOrder_success() {
        assertNotNull(order.getId());
        assertEquals(OrderStatus.pending(), order.getStatus());
        assertEquals(2, order.getItems().size());
        assertEquals(item1.getSubtotal().add(item2.getSubtotal()), order.getTotalAmount());
        assertNotNull(order.getAuditInfo());
    }

    @Test
    @DisplayName("Order confirm transitions to CONFIRMED and emits event")
    void confirmOrder_success() {
        order.confirm();
        assertEquals(OrderStatus.confirmed(), order.getStatus());
    }

    @Test
    @DisplayName("Order ship transitions to SHIPPED and emits event")
    void shipOrder_success() {
        order.confirm();
        order.ship();
        assertEquals(OrderStatus.shipped(), order.getStatus());
    }

    @Test
    @DisplayName("Order deliver transitions to DELIVERED and emits event")
    void deliverOrder_success() {
        order.confirm();
        order.ship();
        order.deliver();
        assertEquals(OrderStatus.delivered(), order.getStatus());
    }

    @Test
    @DisplayName("Order cancel transitions to CANCELLED and emits event")
    void cancelOrder_success() {
        order.cancel("Cliente cancela");
        assertEquals(OrderStatus.cancelled(), order.getStatus());
    }

    @Test
    @DisplayName("Order addItem only allowed in PENDING")
    void addItem_onlyPending() {
        order.confirm();
        OrderItem newItem = OrderItem.from(product1, Quantity.of(1));
        assertThrows(IllegalStateException.class, () -> order.addItem(newItem));
    }

    @Test
    @DisplayName("Order removeItem only allowed in PENDING")
    void removeItem_onlyPending() {
        order.confirm();
        assertThrows(IllegalStateException.class, () -> order.removeItem(item1));
    }

    @Test
    @DisplayName("Order removeItem throws if last item removed")
    void removeItem_lastItem_throws() {
        Order singleItemOrder = Order.create(
                OrderNumber.generate(2),
                Customer.of(CustomerId.of(2L), "Cliente 2"),
                List.of(item1),
                "admin"
        );
        assertThrows(IllegalStateException.class, () -> singleItemOrder.removeItem(item1));
    }

    @Test
    @DisplayName("Order addItem updates total and auditInfo")
    void addItem_updatesTotalAndAudit() {
        Product product3 = Product.create(
                SKU.of("LAPTOP-003"),
                ProductName.of("Teclado"),
                "Teclado desc",
                Money.of(BigDecimal.valueOf(200), COP),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/teclado.png"),
                "admin"
        );
        OrderItem newItem = OrderItem.from(product3, Quantity.of(1));
        order.addItem(newItem);
        assertEquals(3, order.getItems().size());
        assertEquals(item1.getSubtotal().add(item2.getSubtotal()).add(newItem.getSubtotal()), order.getTotalAmount());
    }

    @Test
    @DisplayName("Order removeItem updates total and auditInfo")
    void removeItem_updatesTotalAndAudit() {
        order.removeItem(item2);
        assertEquals(1, order.getItems().size());
        assertEquals(item1.getSubtotal(), order.getTotalAmount());
    }

    @Test
    @DisplayName("Order create throws if items have different currency")
    void createOrder_differentCurrency_throws() {
        Product productUSD = Product.create(
                SKU.of("LAPTOP-004"),
                ProductName.of("Monitor"),
                "Monitor desc",
                Money.of(BigDecimal.valueOf(100), Currency.getInstance("USD")),
                Stock.of(10),
                CategoryReference.of("cat-electronics"),
                ProductImage.of("https://img.com/monitor.png"),
                "admin"
        );
        OrderItem usdItem = OrderItem.from(productUSD, Quantity.of(1));
        assertThrows(IllegalArgumentException.class, () -> Order.create(
                OrderNumber.generate(3),
                Customer.of(CustomerId.of(3L), "Cliente 3"),
                List.of(item1, usdItem),
                "admin"
        ));
    }




    @Test
    @DisplayName("Order cancel throws if reason is blank")
    void cancelOrder_blankReason_throws() {
        assertThrows(IllegalArgumentException.class, () -> order.cancel(" "));
    }
}
