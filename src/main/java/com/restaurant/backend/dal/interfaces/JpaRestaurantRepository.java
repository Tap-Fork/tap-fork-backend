package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.dal.models.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;


public interface JpaRestaurantRepository extends JpaRepository<Restaurant, Long> {

}
