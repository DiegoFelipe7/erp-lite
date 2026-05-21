package com.sofka.erplite.domain.models.order;

import com.sofka.erplite.domain.shared.ddd.Entity;
import com.sofka.erplite.domain.models.order.vo.OrderItemId;
import com.sofka.erplite.domain.models.product.Product;
import com.sofka.erplite.domain.models.product.vo.ProductId;
import com.sofka.erplite.domain.shared.vo.Money;
import com.sofka.erplite.domain.shared.vo.Quantity;
import lombok.Getter;

import java.util.Objects;

@Getter
public class OrderItem extends Entity<OrderItemId> {

    private ProductId productReference;
    private String productName;
    private Quantity quantity;
    private Money unitPrice;
    private Money subtotal;

    protected OrderItem() {
        super(null);
    }

    public static OrderItem from(Product product, Quantity quantity) {
        Objects.requireNonNull(product, "Product cannot be null");
        Objects.requireNonNull(quantity, "Quantity cannot be null");

        if (!product.isActive()) {
            throw new IllegalArgumentException("Cannot create order item for inactive product: " + product.getSku().value());
        }
        if (!product.hasAvailableStock(quantity.value())) {
            throw new IllegalArgumentException(
                    "Insufficient stock for product " + product.getSku().value() +
                            ". Required: " + quantity.value() + ", Available: " + product.getStock().value()
            );
        }

        OrderItemId orderItemId = OrderItemId.generate();
        Money unitPrice = product.getPrice();
        Money subtotal = unitPrice.multiply(quantity);

        return new OrderItem(
                orderItemId,
                product.getId(),
                product.getName().value(),
                quantity,
                unitPrice,
                subtotal
        );
    }

    private OrderItem(
            OrderItemId id,
            ProductId productReference,
            String productName,
            Quantity quantity,
            Money unitPrice,
            Money subtotal
    ) {
        super(id);
        this.productReference = productReference;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = subtotal;
    }


    public Money calculateSubtotal() {
        return this.unitPrice.multiply(this.quantity);
    }
}