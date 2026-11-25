package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderItemDomain;

import java.util.List;

public interface OrderItemRepository {
    public List<OrderItemDomain> findByOrderId(Long orderId);
}
