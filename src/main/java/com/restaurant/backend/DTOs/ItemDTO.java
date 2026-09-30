package com.restaurant.backend.DTOs;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;

public record ItemDTO(
        String name,
        Double price,
        String description,
        Category category,
        String subCategory,
        Status status
) { }
