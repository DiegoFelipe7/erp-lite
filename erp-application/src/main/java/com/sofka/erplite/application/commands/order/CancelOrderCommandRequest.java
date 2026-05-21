package com.sofka.erplite.application.commands.order;

import com.sofka.erplite.domain.interfaces.ICommand;
import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record CancelOrderCommandRequest(
        @NotBlank(message = "Order ID cannot be null or blank")
        @Pattern(
                regexp = "^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$",
                message = "Order ID must be a valid UUID"
        )
        String orderId,

        @NotBlank(message = "Cancellation reason cannot be null or blank")
        @Size(min = 10, max = 500, message = "Reason must be between 10 and 500 characters")
        String reason
) implements ICommand<Void> {


}
