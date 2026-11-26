package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderDTO(
        Long tableId,
        LocalDate createdAt,
        OrderItemStatus status,
        List<OrderItemDTO> items
) {
    public OrderDTO(
            Long tableId,
            LocalDate createdAt,
            OrderItemStatus status
    ) {
        this(tableId, createdAt, status, null);
    }
}
