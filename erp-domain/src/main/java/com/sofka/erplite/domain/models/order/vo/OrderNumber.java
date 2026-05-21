package com.sofka.erplite.domain.models.order.vo;

import java.time.Year;
import java.util.Objects;
import java.util.regex.Pattern;

public record OrderNumber(String value) {
    private static final Pattern ORDER_NUMBER_PATTERN = Pattern.compile("^ORD-\\d{4}-\\d{3}$");

    public OrderNumber {
        Objects.requireNonNull(value, "Order number cannot be null");
        if (!ORDER_NUMBER_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid order number format. Expected pattern: ORD-YYYY-NNN, got: " + value);
        }
    }

    public static OrderNumber of(String value) {
        return new OrderNumber(value);
    }

    public static OrderNumber generate(int sequence) {
        if (sequence < 1 || sequence > 999) {
            throw new IllegalArgumentException("Sequence must be between 1 and 999");
        }
        int currentYear = Year.now().getValue();
        String orderNumber = String.format("ORD-%d-%03d", currentYear, sequence);
        return new OrderNumber(orderNumber);
    }
}
