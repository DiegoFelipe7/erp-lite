package com.sofka.erplite.domain.shared.response;

import java.time.LocalDateTime;

public record BaseResponse<T>(
        T data,
        LocalDateTime date
) {

    public static <T> BaseResponse<T> of(T data) {
        return new BaseResponse<>(data, LocalDateTime.now());
    }
}
