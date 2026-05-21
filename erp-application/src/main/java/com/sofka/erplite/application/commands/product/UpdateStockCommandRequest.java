package com.sofka.erplite.application.commands.product;

import com.sofka.erplite.domain.interfaces.ICommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;

@Builder
public record UpdateStockCommandRequest(
        @NotBlank(message = "Product ID cannot be null or blank")
        String productId,

        @NotNull(message = "Quantity cannot be null")
        Integer quantity,

        @NotBlank(message = "Reason cannot be null or blank")
        @Size(min = 3, max = 100, message = "Reason must be between 3 and 100 characters")
        String reason,

        @NotNull(message = "Quantity cannot be null")
        Boolean isIncrease
) implements ICommand<Void> {

}
