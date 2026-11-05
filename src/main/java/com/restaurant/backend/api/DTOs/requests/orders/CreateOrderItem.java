package com.restaurant.backend.api.DTOs.requests.orders;

import jakarta.validation.constraints.NotNull;

public record CreateOrderItem(
        @NotNull Long itemId
) { }
