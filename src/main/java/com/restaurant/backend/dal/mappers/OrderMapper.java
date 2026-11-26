package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.models.Order;

import java.util.Collections;
import java.util.List;

public class OrderMapper {
    // Constructor
    public OrderDomain toDomain(Order order) {
        return new OrderDomain(
                order.getId(),
                order.getTableId(),
                order.getOrderNumber(),
                order.getCreatedAt(),
                order.getStatus()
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
                domain.getStatus()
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
