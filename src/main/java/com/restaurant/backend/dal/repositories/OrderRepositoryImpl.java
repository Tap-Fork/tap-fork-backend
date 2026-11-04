package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.interfaces.JpaOrderRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.mappers.ItemMapper;
import com.restaurant.backend.dal.mappers.OrderMapper;
import com.restaurant.backend.dal.models.Order;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    private final JpaOrderRepository jpaOrderRepository;
    private final OrderMapper orderMapper;

    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository, OrderMapper orderMapper) {
        this.jpaOrderRepository = jpaOrderRepository;
        this.orderMapper = orderMapper;
    }

    @Override
    public OrderDomain save(OrderDomain order) {

        Order entity = orderMapper.toEntity(order);

        Order saved = jpaOrderRepository.save(entity);

        return orderMapper.toDomain(saved);
    }
}
