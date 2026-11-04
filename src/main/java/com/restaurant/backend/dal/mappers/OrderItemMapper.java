package com.restaurant.backend.dal.mappers;
  
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.dal.models.OrderItem;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class OrderItemMapper {
    public OrderItemDomain toDomain(OrderItem entity) {
        return new OrderItemDomain(
                entity.getId(),
                entity.getOrderId(),
                entity.getItemId(),
                entity.getStatus()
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
