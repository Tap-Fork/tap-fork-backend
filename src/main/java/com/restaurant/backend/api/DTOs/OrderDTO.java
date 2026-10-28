package com.restaurant.backend.api.DTOs;

import java.util.Date;

public record OrderDTO (
        Long tableId,
        Long orderNumber,
        Date createdAt
) {

}
