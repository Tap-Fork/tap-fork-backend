package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.dal.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaOrderRepository extends JpaRepository<Order, Long> {

}
