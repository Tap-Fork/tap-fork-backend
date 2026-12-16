package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import lombok.Getter;
import lombok.Setter;

public class ItemDomain {
    @Getter
    @Setter
    private Long id;
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private double price;
    @Getter
    @Setter
    private String description;
    @Getter
    @Setter
    private Category category;
    @Getter
    @Setter
    private String subCategory;
    @Getter
    @Setter
    private Status status;
    @Getter
    @Setter
    private Integer totalOrdered;

    public ItemDomain(
            Long id,
            String name,
            Double price,
            String description,
            Category category,
            String subCategory,
            Status status,
            Integer totalOrdered
    ) {
            this.id = id;
            this.name = name;
            this.price = price;
            this.description = description;
            this.category = category;
            this.subCategory = subCategory;
            this.status = status;
            this.totalOrdered = totalOrdered;
    }

    public ItemDomain(
            String name,
            Double price,
            String description,
            Category category,
            String subCategory,
            Status status,
            Integer totalOrdered
    ) {
            this.id = null;
            this.name = name;
            this.price = price;
            this.description = description;
            this.category = category;
            this.subCategory = subCategory;
            this.status = status;
            this.totalOrdered = totalOrdered;
    }

}
