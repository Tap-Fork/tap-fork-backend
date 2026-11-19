package com.restaurant.backend.api.DTOs;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public record OrderDTO (
        Long tableId,
        Long orderNumber,
        LocalDate createdAt,
        List<OrderItemDTO> items
) {

}
