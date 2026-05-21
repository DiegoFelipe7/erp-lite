package com.sofka.erplite.domain.shared.vo;

public record Quantity(Integer value) {

    public Quantity {
        if (value == null) {
            throw new IllegalArgumentException("Quantity cannot be null");
        }
        if (value <= 0) {
            throw new IllegalArgumentException("Quantity must be > 0");
        }
    }

    public static Quantity of(int value) {
        return new Quantity(value);
    }
}