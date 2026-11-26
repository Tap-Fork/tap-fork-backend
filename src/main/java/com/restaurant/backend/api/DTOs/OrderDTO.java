package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderDTO(
        Long tableId,
        Long orderNumber,
        LocalDate createdAt,
        List<OrderItemDTO> items
) {
    public OrderDTO(
            Long tableId,
            Long orderNumber,
            LocalDate createdAt
    ) {
        this(tableId, orderNumber, createdAt, null);
    }
}
