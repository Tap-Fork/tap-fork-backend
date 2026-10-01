package com.restaurant.backend.models;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class SubCategory {

    @Id //tells that it's the primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;


    @OneToMany(mappedBy = "subCategory")
    private List<Item> items = new ArrayList<>();

    public SubCategory(){
    }

    public SubCategory(Long id, String name){
        this.id =id;
        this.name = name;
    }
    public SubCategory(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Item> getItems() {
        return items;
    }

}
