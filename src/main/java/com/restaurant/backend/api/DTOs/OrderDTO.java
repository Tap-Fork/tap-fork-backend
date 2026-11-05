package com.restaurant.backend.api.DTOs;

import java.time.LocalDate;
import java.util.Date;

public record OrderDTO (
        Long tableId,
        Long orderNumber,
        LocalDate createdAt
) {

}
