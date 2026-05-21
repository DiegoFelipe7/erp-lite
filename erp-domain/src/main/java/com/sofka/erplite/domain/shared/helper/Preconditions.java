package com.sofka.erplite.domain.shared.helper;

public final class Preconditions {

    private Preconditions() {
        throw new UnsupportedOperationException("Preconditions is a utility class and cannot be instantiated");
    }

    public static <T> void requireNonNullArgument(T value, String message) {
        if (value == null) {
            throw new IllegalArgumentException(message);
        }
    }

    public static String requireNonBlankArgument(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }

        return value;
    }
}