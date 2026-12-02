package com.restaurant.backend.api.DTOs.responses.orders;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.time.LocalDate;
import java.util.List;

public record GetOrderResponse(
        Long tableId,
        LocalDate createdAt,
        OrderItemStatus status,
        List<GetOrderItemResponse> items
) { }
