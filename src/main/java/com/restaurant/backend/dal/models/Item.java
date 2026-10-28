package com.restaurant.backend.dal.models;

import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "item")
public class Item {
    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Getter
    @Setter
    @Column(name = "name")
    private String name;

    @Getter
    @Setter
    @Column(name = "price")
    private double price;

    @Getter
    @Setter
    @Column(name = "description")
    private String description;

    @Getter
    @Setter
    @Column(name = "category")
    @Enumerated(EnumType.ORDINAL)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "subcategory_id")
    private SubCategory subCategory;

    @Getter
    @Setter
    @Column(name = "status")
    @Enumerated(EnumType.ORDINAL)
    private Status status;

    public Item() {
    }

    public Item(
            String name,
            Double price,
            String description,
            Category category,
            Status status,
            SubCategory subCategory
    ) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
        this.status = status;
        this.subCategory = subCategory;
    }

    public Item(
            Long id,
            String name,
            Double price,
            String description,
            Category category,
            Status status,
            SubCategory subCategory
    ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.status = status;
        this.subCategory = subCategory;
    }
    }

    public void setSubCategory(SubCategory subCategory) {
        this.subCategory = subCategory;
    }
}
