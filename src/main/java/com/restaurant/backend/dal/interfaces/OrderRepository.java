package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.OrderDomain;
import org.springframework.cglib.core.Local;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;


public interface OrderRepository {

    OrderDomain save(OrderDomain order);

    Optional<OrderDomain> findById(Long id);

    Optional<Long> findLastOrderNumber(LocalDate date);

        Optional<OrderDomain> findOrderByOrderNumberAndCreatedAt(Long orderNumber, LocalDate createdAt);

    BigDecimal calculateRevenueBetweenDates(
            LocalDate startDate,
            LocalDate endDate
    );

    List<Long> findActiveTableIds(LocalDate date);

    int markTableAsPaid(Long tableId, LocalDate date);
}
