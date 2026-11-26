package com.restaurant.backend.api.DTOs.responses;

import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;

public record GetItemResponse(
        String name,
        Double price,
        String description,
        Category category,
        String subCategory,
        Status status
) { }