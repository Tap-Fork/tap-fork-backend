package com.restaurant.backend.models;

import jakarta.persistence.*;


@Entity
@Table(name = "item")
public class item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "price")
    private double price;

    @Column(name = "category")
    private String category; // SHOULD BE ENUM LATER FOOD/DRINK

    @Column(name = "subcategory")
    private String subCategory; // SHOULD BE ENUM LATER AND LIST IF APPLICABLE

    @Column(name = "status")
    private String status; // SHOULD BE ENUM LATER AVAILABLE/UNAVAILABLE/ON SALE ETC





}
