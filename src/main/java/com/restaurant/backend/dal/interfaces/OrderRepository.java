package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderDomain;

import java.time.LocalDate;
import java.util.Optional;

public interface OrderRepository {

    OrderDomain save(OrderDomain order);

    Optional<OrderDomain> findById(Long id);

    Optional<Long> findLastOrderNumber(LocalDate date);
}
