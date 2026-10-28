package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.enums.OrderItemStatus;

import java.util.Date;

public record OrderItemDTO (
        Long orderId,
        Long itemId,
        OrderItemStatus status
) {

}
