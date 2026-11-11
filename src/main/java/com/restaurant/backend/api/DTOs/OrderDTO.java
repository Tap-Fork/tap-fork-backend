package com.restaurant.backend.api.DTOs;

import java.util.Date;
import java.util.List;

public record OrderDTO (
        Long tableId,
        Long orderNumber,
        Date createdAt,
        List<OrderItemDTO> items
) {

}
