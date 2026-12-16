package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.math.BigDecimal;

public record OrderItemDTO (
        Long orderId,
        Long itemId,
        OrderItemStatus status,
        Integer quantity,
        BigDecimal unitPrice
) {

}
