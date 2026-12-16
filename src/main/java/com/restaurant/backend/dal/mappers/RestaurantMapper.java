package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.RestaurantDomain;
import com.restaurant.backend.dal.models.Order;
import com.restaurant.backend.dal.models.Restaurant;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class RestaurantMapper {
    public RestaurantDomain toDomain(Restaurant entity) {
        return new RestaurantDomain(
                entity.getId(),
                entity.getTargetRevenue()
        );
    }

    // Method
    public List<RestaurantDomain> listToDomain(List<Restaurant> entities) {
        List<RestaurantDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (Restaurant entity : entities)
        {
            domains.add(toDomain(entity));
        }
        return domains;
    }

    // Method
    public Restaurant toEntity(RestaurantDomain domain) {
        return new Restaurant(
                domain.getId(),
                domain.getTargetRevenue()
        );
    }

    // Method
    public List<Restaurant> listToEntity(List<RestaurantDomain> domains) {
        List<Restaurant> entities = new java.util.ArrayList<>(Collections.emptyList());
        for (RestaurantDomain domain : domains)
        {
            entities.add(toEntity(domain));
        }
        return entities;
    }
}
