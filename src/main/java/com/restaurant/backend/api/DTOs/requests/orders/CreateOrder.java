package com.restaurant.backend.api.DTOs.requests.orders;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record CreateOrder(
        @NotNull @Positive Long tableId,
        @NotEmpty List<@Valid CreateOrderItem> items
) {
}
