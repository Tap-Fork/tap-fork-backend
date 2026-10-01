package com.restaurant.backend.DTOs;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;
import com.restaurant.backend.models.Item;

public record ItemDTO(
        String name,
        Double price,
        String description,
        Category category,
        String subCategory,
        Status status
) {
    public ItemDTO(Item item) {
        this(
                item.getName(),
                item.getPrice(),
                item.getDescription(),
                item.getCategory(),
                item.getSubCategory(),
                item.getStatus()
        );
    }
}
