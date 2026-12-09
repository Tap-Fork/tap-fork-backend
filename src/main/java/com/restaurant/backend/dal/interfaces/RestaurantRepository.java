package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.RestaurantDomain;

public interface RestaurantRepository {
    RestaurantDomain findById(Long id);

    void save(RestaurantDomain domain);
}
