package com.restaurant.backend.api.DTOs.requests.orders;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record CreateOrder(
        @NotNull Long tableId,
        @NotNull Long orderNumber,
        @NotEmpty List<@Valid CreateOrderItem> items
) {
}
