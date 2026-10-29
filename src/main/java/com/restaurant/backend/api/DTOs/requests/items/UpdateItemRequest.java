package com.restaurant.backend.api.DTOs.requests.items;

import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateItemRequest(
        @NotBlank(message = "Name is required")
        @Size(max = 100, message = "Name cannot exceed 100 characters")
        String name,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than 0")
        Double price,

        @NotBlank(message = "Description is required")
        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description,

        @NotNull(message = "Category is required")
        Category category,

        @NotBlank(message = "Subcategory is required")
        @Size(max = 100, message = "Subcategory cannot exceed 100 characters")
        String subCategory,

        @NotNull(message = "Status is required")
        Status status,

        String imageUrl
) {
}
