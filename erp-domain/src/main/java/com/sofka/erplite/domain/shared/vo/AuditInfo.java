package com.sofka.erplite.domain.shared.vo;

import java.time.Instant;
import java.util.Objects;

public record AuditInfo(String createdBy, Instant createdAt, Instant updatedAt) {
    public AuditInfo {
        if (createdBy == null || createdBy.isBlank()) {
            throw new IllegalArgumentException("CreatedBy cannot be null or blank");
        }
        Objects.requireNonNull(createdAt, "CreatedAt cannot be null");
        Objects.requireNonNull(updatedAt, "UpdatedAt cannot be null");
    }
    public static AuditInfo create(String createdBy, Instant timestamp) {
        Objects.requireNonNull(timestamp, "Timestamp cannot be null");
        return new AuditInfo(createdBy, timestamp, timestamp);
    }

    public AuditInfo updateTimestamp() {
        return new AuditInfo(this.createdBy, this.createdAt, updatedAt);
    }
}