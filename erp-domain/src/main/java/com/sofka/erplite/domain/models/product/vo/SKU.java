package com.sofka.erplite.domain.models.product.vo;

import com.sofka.erplite.domain.shared.helper.Preconditions;

import java.util.regex.Pattern;

public record SKU(String value) {

    private static final Pattern PATTERN = Pattern.compile("^[A-Z]+-\\d{3}$");

    public SKU {
        Preconditions.requireNonBlankArgument(value, "SKU cannot be null or blank");
        if (!PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("SKU must match pattern: [A-Z]+-\\d{3}");
        }
    }

    public static SKU of(String value) {
        return new SKU(value);
    }
}