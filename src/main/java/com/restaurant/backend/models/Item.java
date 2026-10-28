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
    @Column(nullable = false)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private double price;

    @Column(name = "description")
    private String description;

    @Column(name = "category")
    @Enumerated(EnumType.STRING)
    private Category category;

    @ManyToOne
    @JoinColumn(name = "subcategory_id")
    private SubCategory subCategory;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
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
        this.status = status;
        this.subCategory = subCategory;
    }


    public Long getId() {
        return id;
    }

    public void setSubCategory(SubCategory subCategory) {
        this.subCategory = subCategory;
    }
}
