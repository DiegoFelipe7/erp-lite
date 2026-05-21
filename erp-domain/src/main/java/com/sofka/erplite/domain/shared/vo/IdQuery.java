package com.sofka.erplite.domain.shared.vo;

import com.sofka.erplite.domain.interfaces.IQuery;
import com.sofka.erplite.domain.shared.helper.Preconditions;

public record IdQuery(String id) implements IQuery<String> {

    public IdQuery {
        Preconditions.requireNonBlankArgument(id, "Id cannot be null or blank");
    }

    public static IdQuery of(String value) {
        return new IdQuery(value);
    }
}
