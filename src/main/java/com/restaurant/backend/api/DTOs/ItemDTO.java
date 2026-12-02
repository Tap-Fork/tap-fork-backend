package com.restaurant.backend.api.DTOs;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;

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

    public ItemDTO(ItemDomain item) {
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