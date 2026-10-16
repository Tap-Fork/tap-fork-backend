package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.dal.models.Order;
import com.restaurant.backend.dal.models.OrderItem;

import java.util.Collections;
import java.util.List;

public class OrderItemMapper {
    public OrderItemDomain toDomain(OrderItem orderitem) {
        return new OrderItemDomain(
                orderitem.getId(),
                orderitem.getOrderId(),
                orderitem.getItemId(),
                orderitem.getStatus()
        );
    }

    public OrderItem toEntity(OrderItemDomain domain) {
        return new OrderItem(
                domain.getId(),
                domain.getOrderId(),
                domain.getItemId(),
                domain.getStatus()
        );
    }
}
