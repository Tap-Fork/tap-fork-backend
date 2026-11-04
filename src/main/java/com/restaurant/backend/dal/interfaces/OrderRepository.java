package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderDomain;

public interface OrderRepository {

    OrderDomain save(OrderDomain order);
}
