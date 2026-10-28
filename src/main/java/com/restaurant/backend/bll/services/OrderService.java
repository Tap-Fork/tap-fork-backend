package com.restaurant.backend.bll.services;

import com.restaurant.backend.dal.interfaces.JpaOrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final JpaOrderRepository orderRepository;

    public OrderService(JpaOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
}
