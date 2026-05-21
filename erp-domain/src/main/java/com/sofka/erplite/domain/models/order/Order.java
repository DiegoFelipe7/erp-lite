package com.sofka.erplite.domain.models.order;

import com.sofka.erplite.domain.shared.ddd.AggregateRoot;
import com.sofka.erplite.domain.models.order.events.*;
import com.sofka.erplite.domain.models.order.vo.*;
import com.sofka.erplite.domain.shared.helper.Preconditions;
import com.sofka.erplite.domain.shared.vo.AuditInfo;
import com.sofka.erplite.domain.shared.vo.Money;
import lombok.Getter;

import java.time.Instant;
import java.util.*;

@Getter
public class Order extends AggregateRoot<OrderId> {

    private OrderNumber orderNumber;
    private Customer customer;
    private OrderStatus status;
    private List<OrderItem> items;
    private Money totalAmount;
    private AuditInfo auditInfo;

    protected Order() {
        super(null);
    }

    private Order(
            OrderId id,
            OrderNumber orderNumber,
            Customer customer,
            OrderStatus status,
            List<OrderItem> items,
            Money totalAmount,
            AuditInfo auditInfo
    ) {
        super(id);
        this.orderNumber = orderNumber;
        this.customer = customer;
        this.status = status;
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.auditInfo = auditInfo;
    }


    public static Order create(
            OrderNumber orderNumber,
            Customer customer,
            List<OrderItem> items,
            String createdBy
    ) {
        Objects.requireNonNull(orderNumber, "Order number cannot be null");
        Objects.requireNonNull(customer, "Customer cannot be null");
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("Order must have at least one item");
        }

        validateItems(items);

        OrderId orderId = OrderId.generate();
        OrderStatus status = OrderStatus.pending();
        Money totalAmount = calculateTotal(items);
        Instant now = Instant.now();
        AuditInfo auditInfo = AuditInfo.create(createdBy, now);

        Order order = new Order(
                orderId,
                orderNumber,
                customer,
                status,
                items,
                totalAmount,
                auditInfo
        );

        order.registerEvent(new OrderCreated(
                orderId,
                customer.customerId(),
                customer.customerName(),
                totalAmount,
                now
        ));

        return order;
    }

    public void confirm() {
        OrderStatus nextStatus = OrderStatus.confirmed();
        validateTransition(nextStatus);

        this.status = nextStatus;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new OrderConfirmed(this.id, Instant.now()));
    }


    public void ship() {
        OrderStatus nextStatus = OrderStatus.shipped();
        validateTransition(nextStatus);

        this.status = nextStatus;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new OrderShipped(this.id, Instant.now()));
    }


    public void deliver() {
        OrderStatus nextStatus = OrderStatus.delivered();
        validateTransition(nextStatus);

        this.status = nextStatus;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new OrderDelivered(this.id, Instant.now()));
    }

    public void cancel(String reason) {

        Preconditions.requireNonBlankArgument(reason, "Cancellation reason cannot be null or blank");
        OrderStatus nextStatus = OrderStatus.cancelled();
        validateTransition(nextStatus);

        this.status = nextStatus;
        this.auditInfo = this.auditInfo.updateTimestamp();

        registerEvent(new OrderCancelled(this.id, reason, Instant.now()));
    }


    public void addItem(OrderItem item) {
        if (!this.status.isPending()) {
            throw new IllegalStateException("Cannot add items to order in status: " + this.status.value());
        }
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }

        this.items.add(item);
        this.totalAmount = calculateTotal(this.items);
        this.auditInfo = this.auditInfo.updateTimestamp();
    }

    public void removeItem(OrderItem item) {
        if (!this.status.isPending()) {
            throw new IllegalStateException("Cannot remove items from order in status: " + this.status.value());
        }
        if (item == null) {
            throw new IllegalArgumentException("Order item cannot be null");
        }
        if (!this.items.remove(item)) {
            throw new IllegalArgumentException("Item not found in order");
        }
        if (this.items.isEmpty()) {
            throw new IllegalStateException("Order must have at least one item");
        }

        this.totalAmount = calculateTotal(this.items);
        this.auditInfo = this.auditInfo.updateTimestamp();
    }


    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    private static Money calculateTotal(List<OrderItem> items) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Cannot calculate total for empty order");
        }

        Money total = items.get(0).getSubtotal();
        for (int i = 1; i < items.size(); i++) {
            total = total.add(items.get(i).getSubtotal());
        }

        return total;
    }

    private static void validateItems(List<OrderItem> items) {
        if (items.isEmpty()) {
            throw new IllegalArgumentException("Order items cannot be empty");
        }

        Currency firstCurrency = items.getFirst().getUnitPrice().currency();

        items.forEach(item -> {
            if (!item.getUnitPrice().currency().equals(firstCurrency)) {
                throw new IllegalArgumentException(
                        "All items must have the same currency. Expected: " + firstCurrency +
                                ", found: " + item.getUnitPrice().currency()
                );
            }

            Money calculatedSubtotal = item.calculateSubtotal();
            if (!item.getSubtotal().equals(calculatedSubtotal)) {
                throw new IllegalArgumentException(
                        "Item subtotal mismatch. Expected: " + calculatedSubtotal +
                                ", found: " + item.getSubtotal()
                );
            }

        });
    }


    private void validateTransition(OrderStatus nextStatus) {
        if (!this.status.canTransitionTo(nextStatus)) {
            throw new IllegalStateException(
                    "Invalid status transition from " + this.status.value() +
                            " to " + nextStatus.value()
            );
        }
    }
}
