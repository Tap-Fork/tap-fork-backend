package com.restaurant.backend.api.DTOs.requests.items;

import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;

public record CreateItemRequest(
        String name,
        Double price,
        String description,
        Category category,
        String subCategory,
        Status status
) { }
