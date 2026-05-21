package com.sofka.erplite.application.commands.order;

import com.sofka.erplite.domain.interfaces.ICommand;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Builder;

@Builder
public record UpdateOrderStatusCommandRequest(

        @NotBlank(message = "Order ID cannot be null or blank")
        @Pattern(
                regexp = "^[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}$",
                message = "Order ID must be a valid UUID"
        )
        String orderId,

        @NotBlank(message = "New status cannot be null or blank")
        @Pattern(
                regexp = "^(CONFIRMED|SHIPPED|DELIVERED)$",
                message = "Status must be one of: CONFIRMED, SHIPPED, DELIVERED. Use CancelOrderCommand to cancel an order."
        )
        String newStatus
) implements ICommand<Void> {

    private static final String CONFIRMED = "CONFIRMED";
    private static final String SHIPPED = "SHIPPED";
    private static final String DELIVERED = "DELIVERED";


}
