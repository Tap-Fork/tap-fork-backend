package com.restaurant.backend.api.DTOs.requests.orders;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;
import java.util.Map;

public record CreateOrderItem(
        @NotNull Long itemId,
        @Positive Integer quantity,
        Map<String, String> choices,
        List<String> removedIngredients
) {
    public CreateOrderItem {
        if (quantity == null) {
            quantity = 1;
        }
    }

    public CreateOrderItem(Long itemId) {
        this(itemId, 1, null, null);
    }
}
