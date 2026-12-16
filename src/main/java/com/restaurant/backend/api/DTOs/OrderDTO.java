package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderDTO(
        Long tableId,
        Long orderNumber,
        LocalDate createdAt,
        OrderItemStatus status,
        List<OrderItemDTO> items
) {
    public OrderDTO(
            Long tableId,
            Long orderNumber,
            LocalDate createdAt,
            OrderItemStatus status
    ) {
        this(tableId, orderNumber, createdAt, status, null);
    }
}
