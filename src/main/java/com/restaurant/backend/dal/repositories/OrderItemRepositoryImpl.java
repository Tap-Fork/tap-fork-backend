package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.JpaOrderItemRepository;
import com.restaurant.backend.dal.mappers.OrderItemMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OrderItemRepositoryImpl implements OrderItemRepository {
    private final JpaOrderItemRepository repository;
    private final OrderItemMapper mapper = new OrderItemMapper();

    public OrderItemRepositoryImpl(JpaOrderItemRepository repository) {
        this.repository = repository;
    }

    public List<OrderItemDomain> findByOrderId(Long orderId) {
        return repository.findByOrderId(orderId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
