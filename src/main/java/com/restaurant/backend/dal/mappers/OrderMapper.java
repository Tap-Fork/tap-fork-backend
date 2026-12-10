package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.models.Order;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class OrderMapper {
    public OrderDomain toDomain(Order entity) {
        return new OrderDomain(
                entity.getId(),
                entity.getTableId(),
                entity.getOrderNumber(),
                entity.getCreatedAt(),
                entity.getTotal(),
                null,
                entity.getStatus(),
                entity.isPaid()
        );
    }

    // Method
    public List<OrderDomain> listToDomain(List<Order> orders) {
        List<OrderDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (Order order : orders)
        {
            domains.add(toDomain(order));
        }
        return domains;
    }

    // Method
    public Order toEntity(OrderDomain domain) {
        return new Order(
                domain.getId(),
                domain.getTableId(),
                domain.getOrderNumber(),
                domain.getCreatedAt(),
                domain.getTotal(),
                domain.getStatus(),
                domain.isPaid()
        );
    }

    // Method
    public List<Order> listToEntity(List<OrderDomain> domains) {
        List<Order> entities = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderDomain domain : domains)
        {
            entities.add(toEntity(domain));
        }
        return entities;
    }
}
