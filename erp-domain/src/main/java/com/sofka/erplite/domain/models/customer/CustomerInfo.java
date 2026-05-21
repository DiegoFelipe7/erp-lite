package com.sofka.erplite.domain.models.customer;

import com.sofka.erplite.domain.shared.helper.Preconditions;

import java.util.Objects;

public record CustomerInfo(
        Long id,
        String name,
        String email,
        String phone,
        String address,
        String city,
        String zipcode,
        String companyName
) {

    public CustomerInfo {
        Objects.requireNonNull(name, "name cannot be null");
        Preconditions.requireNonBlankArgument(name, "name cannot be blank");
    }
}