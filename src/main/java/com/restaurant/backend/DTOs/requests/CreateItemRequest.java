package com.restaurant.backend.DTOs.requests;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;

public record CreateItemRequest(
        String name,
        Double price,
        String description,
        Category category,
        Status status,
        Long subCategoryId
) { }
