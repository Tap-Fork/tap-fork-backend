package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderDomain;
import org.springframework.cglib.core.Local;

import java.time.LocalDate;
import java.util.Date;
import java.util.Optional;

public interface OrderRepository {

    Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, LocalDate date);

    OrderDomain save(OrderDomain order);

}
