package com.restaurant.backend.DTOs.requests.items;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;

public record CreateItemRequest(
        String name,
        Double price,
        String description,
        Category category,
        String subCategory,
        Status status
) { }
