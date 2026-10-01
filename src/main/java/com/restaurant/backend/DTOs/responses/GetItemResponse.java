package com.restaurant.backend.DTOs.responses;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;

public record GetItemResponse(
        String name,
        Double price,
        String description,
        Category category,
        Status status
) { }
