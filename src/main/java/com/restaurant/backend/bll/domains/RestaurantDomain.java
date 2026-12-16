package com.restaurant.backend.bll.domains;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

public class RestaurantDomain {
    @Getter
    @Setter
    private Long id;

    @Getter
    @Setter
    private BigDecimal targetRevenue;

    public RestaurantDomain(Long id, BigDecimal targetRevenue) {
        this.id = id;
        this.targetRevenue = targetRevenue;
    }
}
