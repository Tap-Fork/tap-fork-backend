package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.JpaOrderItemRepository;
import com.restaurant.backend.dal.mappers.OrderItemMapper;
import com.restaurant.backend.dal.models.OrderItem;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderItemRepositoryImpl implements OrderItemRepository {

    private final JpaOrderItemRepository jpaOrderItemRepository;
    private final OrderItemMapper orderItemMapper;

    public OrderItemRepositoryImpl(
            JpaOrderItemRepository jpaOrderItemRepository,
            OrderItemMapper orderItemMapper) {
        this.jpaOrderItemRepository = jpaOrderItemRepository;
        this.orderItemMapper = orderItemMapper;
    }


    @Override
    public Optional<OrderItemDomain> findById(Long id) {
        return jpaOrderItemRepository.findById(id)
                .map(orderItemMapper::toDomain);
    }

    @Override
    public List<OrderItemDomain> findByOrderId(Long orderId) {
        return jpaOrderItemRepository.findByOrderId(orderId)
                .stream()
                .map(orderItemMapper::toDomain)
                .toList();
    }

    @Override
    public OrderItemDomain save(OrderItemDomain orderItem) {
        OrderItem entity = orderItemMapper.toEntity(orderItem);

        OrderItem savedEntity = jpaOrderItemRepository.save(entity);

        return orderItemMapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Long id) {
        jpaOrderItemRepository.deleteById(id);
    }
}
