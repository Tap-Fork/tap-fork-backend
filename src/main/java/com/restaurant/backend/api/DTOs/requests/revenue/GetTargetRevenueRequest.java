package com.restaurant.backend.api.DTOs.requests.revenue;

import jakarta.validation.constraints.NotNull;

public record GetTargetRevenueRequest(
        @NotNull Long restaurantId
) {
}
