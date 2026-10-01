package com.restaurant.backend.models;

import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;
import jakarta.persistence.*;
import lombok.Getter;

import java.time.LocalDateTime;


@Entity
@Table(name = "item")
public class Item {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Column(name = "name")
    private String name;

    @Getter
    @Column(name = "price")
    private double price;

    @Getter
    @Column(name = "description")
    private String description;

    @Getter
    @Column(name = "category")
    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(name = "subcategory")
    private String subCategory; // SHOULD BE ENUM LATER AND LIST IF APPLICABLE

    @Getter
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
            Status status
    ) {
        this.name = name;
        this.price = price;
        this.description = description;
        this.category = category;
        this.status = status;
    }

}
