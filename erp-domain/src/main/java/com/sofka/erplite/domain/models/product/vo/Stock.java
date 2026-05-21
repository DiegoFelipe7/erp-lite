package com.sofka.erplite.domain.models.product.vo;
public record Stock(Integer value) {

    public Stock {
        if (value == null) {
            throw new IllegalArgumentException("Stock cannot be null");
        }
        if (value < 0) {
            throw new IllegalArgumentException("Stock cannot be negative");
        }
    }

    public static Stock of(int value) {
        return new Stock(value);
    }

    public static Stock zero() {
        return new Stock(0);
    }

    public Stock increment(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Increment quantity cannot be negative");
        }
        return new Stock(this.value + quantity);
    }

    public Stock decrement(int quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("Decrement quantity cannot be negative");
        }
        if (this.value - quantity < 0) {
            throw new IllegalArgumentException("Stock cannot be negative after decrement");
        }
        return new Stock(this.value - quantity);
    }

    public boolean hasAvailable(int required) {
        if (required < 0) {
            throw new IllegalArgumentException("Required quantity cannot be negative");
        }
        return this.value >= required;
    }
}