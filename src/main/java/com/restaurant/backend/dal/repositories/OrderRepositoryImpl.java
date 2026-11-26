package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.interfaces.JpaOrderRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.mappers.OrderMapper;
import com.restaurant.backend.dal.models.Order;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public class OrderRepositoryImpl implements OrderRepository {
    private final JpaOrderRepository jpaOrderRepository;
    private final OrderMapper mapper = new OrderMapper();

    // Constructor
    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository) {
        this.jpaOrderRepository = jpaOrderRepository;
    }

    // Method
    @Override
    public Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, LocalDate createdAt) {
        return jpaOrderRepository.findByOrderNumberAndCreatedAt(orderNumber, createdAt)
                .map(mapper::toDomain);
    }

    // Method
    @Override
    public OrderDomain save(OrderDomain order) {
        Order entity = mapper.toEntity(order);
        Order saved = jpaOrderRepository.save(entity);
        return mapper.toDomain(saved);
    }
}
