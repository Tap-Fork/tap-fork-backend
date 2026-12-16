package com.restaurant.backend.api.DTOs.requests.revenue;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record PutTargetRevenueRequest(
        @NotNull Long restaurantId,
        @NotNull @Positive BigDecimal targetRevenue
        ) {
}
