package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.interfaces.JpaOrderRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.mappers.OrderMapper;
import com.restaurant.backend.dal.models.Order;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public class OrderRepositoryImpl implements OrderRepository {
    private final JpaOrderRepository jpaOrderRepository;
    private final OrderMapper mapper = new OrderMapper();

    // Constructor
    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository) {
        this.jpaOrderRepository = jpaOrderRepository;
    }

    // Method
    public Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, Date createdAt) {
        return jpaOrderRepository.findByOrderNumberAndCreatedAt(orderNumber, createdAt)
                .map(mapper::toDomain);
    }
}
