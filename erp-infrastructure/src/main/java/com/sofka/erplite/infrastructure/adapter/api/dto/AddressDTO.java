package com.sofka.erplite.infrastructure.adapter.api.dto;

public record AddressDTO(
        String street,
        String suite,
        String city,
        String zipcode,
        GeoDTO geo
) {}