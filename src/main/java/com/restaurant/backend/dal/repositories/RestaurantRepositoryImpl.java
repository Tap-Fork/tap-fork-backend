package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.RestaurantDomain;
import com.restaurant.backend.dal.interfaces.JpaRestaurantRepository;
import com.restaurant.backend.dal.interfaces.RestaurantRepository;
import com.restaurant.backend.dal.mappers.RestaurantMapper;
import com.restaurant.backend.dal.models.Restaurant;
import org.springframework.stereotype.Repository;

@Repository
public class RestaurantRepositoryImpl implements RestaurantRepository {
    private final JpaRestaurantRepository jpaRestaurantRepository;
    private final RestaurantMapper restaurantMapper = new RestaurantMapper();

    public RestaurantRepositoryImpl(JpaRestaurantRepository jpaRestaurantRepository) {
        this.jpaRestaurantRepository = jpaRestaurantRepository;
    }

    public RestaurantDomain findById(Long id) {
        Restaurant entity = jpaRestaurantRepository.getReferenceById(id);
        RestaurantDomain domain = restaurantMapper.toDomain(entity);
        return domain;
    }

    public void save(RestaurantDomain domain) {
        Restaurant entity = restaurantMapper.toEntity(domain);
        jpaRestaurantRepository.save(entity);
    }
}
