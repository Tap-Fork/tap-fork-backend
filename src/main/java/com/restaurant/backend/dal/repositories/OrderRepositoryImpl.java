package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.interfaces.JpaOrderRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.mappers.ItemMapper;
import com.restaurant.backend.dal.mappers.OrderMapper;
import com.restaurant.backend.dal.models.Order;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;

@Repository
public class OrderRepositoryImpl implements OrderRepository {

    // Constructor
    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository) {

    private final JpaOrderRepository jpaOrderRepository;
    private final OrderMapper orderMapper;

    public OrderRepositoryImpl(JpaOrderRepository jpaOrderRepository, OrderMapper orderMapper) {
        this.jpaOrderRepository = jpaOrderRepository;
        this.orderMapper = orderMapper;
    }

    // Method
    @Override
    public Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, LocalDate createdAt) {
        return jpaOrderRepository.findByOrderNumberAndCreatedAt(orderNumber, createdAt)
                .map(mapper::toDomain);
    @Override
    public BigDecimal calculateRevenueBetweenDates(
            LocalDate startDate,
            LocalDate endDate
    ) {
        return jpaOrderRepository.calculateRevenueBetweenDates(
                startDate,
                endDate
        );
    }
    @Override
    public Optional<Long> findLastOrderNumber(LocalDate date) {
        return jpaOrderRepository.findTopByCreatedAtOrderByOrderNumberDesc(date)
                .map(Order::getOrderNumber);
    }

    @Override
    public Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(
            Long orderNumber, LocalDate createdAt) {

        return jpaOrderRepository
                .findByOrderNumberAndCreatedAt(orderNumber, createdAt)
                .map(orderMapper::toDomain);
    }
    @Override
    public OrderDomain save(OrderDomain order) {

        Order entity = orderMapper.toEntity(order);

        Order saved = jpaOrderRepository.save(entity);

        return orderMapper.toDomain(saved);
    }

    @Override
    public Optional<OrderDomain> findById(Long id) {
        return jpaOrderRepository.findById(id)
                .map(orderMapper::toDomain);
    }

    // Method
    @Override
    public OrderDomain save(OrderDomain order) {
        Order entity = mapper.toEntity(order);
        Order saved = jpaOrderRepository.save(entity);
        return mapper.toDomain(saved);
    }
}

