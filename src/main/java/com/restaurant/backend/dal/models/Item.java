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
    @Enumerated(EnumType.STRING)
    private Category category;

    @Getter
    @Setter
    @Column(name = "subcategory")
    private String subCategory; // SHOULD BE ENUM LATER AND LIST IF APPLICABLE

    @Getter
    @Setter
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    @Getter
    @Setter
    @Column(name = "imageurl")
    private String imageUrl;

    public Item() {
    }

    public Item(
            String name,
            Double price,
            String description,
            Category category,
            String subCategory,
            Status status
    ) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
        this.status = status;
    }

    public Item(
            Long id,
            String name,
            Double price,
            String description,
            Category category,
            String subCategory,
            Status status
    ) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
        this.status = status;
    }

    public Item(
            String name,
            Double price,
            String description,
            Category category,
            String subCategory,
            Status status,
            String imageUrl
    ) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.subCategory = subCategory;
        this.status = status;
        this.imageUrl = imageUrl;
    }
}
