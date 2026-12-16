package com.restaurant.backend.dal.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "restaurant")
public class Restaurant {
    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "targetRevenue")
    private BigDecimal targetRevenue;

    public Restaurant() {

    }

    public Restaurant(Long id, BigDecimal targetRevenue) {
        this.id = id;
        this.targetRevenue = targetRevenue;
    }
}
