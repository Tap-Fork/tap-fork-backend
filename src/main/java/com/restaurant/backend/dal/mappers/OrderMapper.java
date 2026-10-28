package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.models.Order;

import java.util.Collections;
import java.util.List;

public class OrderMapper {
    public OrderDomain toDomain(Order order) {
        return new OrderDomain(
                order.getId(),
                order.getTableId(),
                order.getOrderNumber(),
                order.getCreatedAt()
        );
    }

    public List<OrderDomain> listToDomain(List<Order> orders) {
        List<OrderDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (Order order : orders)
        {
            domains.add(toDomain(order));
        }
        return domains;
    }

    public Order toEntity(OrderDomain domain) {
        return new Order(
                domain.getId(),
                domain.getTableId(),
                domain.getOrderNumber(),
                domain.getCreatedAt()
        );
    }

    public List<Order> listToEntity(List<OrderDomain> domains) {
        List<Order> entities = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderDomain domain : domains)
        {
            entities.add(toEntity(domain));
        }
        return entities;
    }
}
