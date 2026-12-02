package com.restaurant.backend.api.DTOs.responses.orders;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.math.BigDecimal;

public record GetOrderItemResponse(
        Long orderId,
        Long itemId,
        String name,
        OrderItemStatus status,
        Integer quantity,
        BigDecimal unitPrice
) {

}
