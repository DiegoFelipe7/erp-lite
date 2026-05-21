package com.sofka.erplite.application.commands.product;

import com.sofka.erplite.domain.interfaces.ICommand;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record DesactiveCommandRequest(
        @NotBlank(message = "Product ID cannot be null or blank")
        String productId
)implements ICommand<Void> {
}
