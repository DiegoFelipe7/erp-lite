package com.sofka.erplite.application.commands.order;

import com.sofka.erplite.domain.interfaces.ICommand;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CreateOrderCommandRequest(
        @NotNull(message = "Customer ID cannot be null")
        @Min(value = 1, message = "Customer ID must be greater than 0")
        Long customerId,

        @NotNull(message = "Order items cannot be null")
        @NotEmpty(message = "Order must have at least one item")
        @Valid
        List<OrderItemRequest> items,

        @NotBlank(message = "Created by cannot be null or blank")
        String createdBy
) implements ICommand<String> {

    public int getTotalItems() {
        return items != null ? items.size() : 0;
    }

    public record OrderItemRequest(

            @NotBlank(message = "Product ID cannot be null or blank")
            String productId,

            @NotNull(message = "Quantity cannot be null")
            @Min(value = 1, message = "Quantity must be at least 1")
            @Max(value = 1000, message = "Quantity cannot exceed 1000 units per item")
            Integer quantity
    ) {
        public OrderItemRequest {
            if (quantity != null && quantity <= 0) {
                throw new IllegalArgumentException("Quantity must be greater than 0");
            }
        }
    }
}
