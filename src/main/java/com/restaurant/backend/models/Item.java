package com.restaurant.backend.models;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;
import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity
@Table(name = "item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private double price;

    @Column(name = "description")
    private String description;

    @Column(name = "category")
    private Category category;

    @Column(name = "subcategory")
    private String subCategory; // SHOULD BE ENUM LATER AND LIST IF APPLICABLE

    @Column(name = "status")
    private Status status;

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

}
