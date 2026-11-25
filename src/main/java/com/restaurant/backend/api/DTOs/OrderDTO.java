package com.restaurant.backend.api.DTOs;

import java.time.LocalDate;

public record OrderDTO (
        Long tableId,
        Long orderNumber,
        LocalDate createdAt
) {

}
