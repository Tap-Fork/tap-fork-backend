package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderDomain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.Optional;

public interface OrderRepository {
    Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, Date createdAt);

    BigDecimal calculateRevenueBetweenDates(
            Date startDate,
            Date endDate
    );
}
