package com.sofka.erplite.infrastructure.mongo.shared.dto;

public record ProductSpecifications(
        String processor,
        String ram,
        String storage,
        String display,
        String weight
) {}
