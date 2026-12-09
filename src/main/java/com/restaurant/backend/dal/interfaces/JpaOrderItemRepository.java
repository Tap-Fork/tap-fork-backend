package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import com.restaurant.backend.dal.models.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface JpaOrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByOrderId(Long orderId);
}

