package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.dal.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import java.time.LocalDate;
import java.util.Optional;

public interface JpaOrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumberAndCreatedAt(Long orderNumber, Date createdAt);

    @Query("""
    SELECT SUM(i.price * oi.quantity)
    FROM OrderItem oi
    JOIN oi.order o
    JOIN oi.item i
    WHERE o.createdAt >= :startDate
      AND o.createdAt < :endDate
""")
    BigDecimal calculateRevenueBetweenDates(
            @Param("startDate") Date startDate,
            @Param("endDate") Date endDate
    );
    Optional<Order> findTopByCreatedAtOrderByOrderNumberDesc(LocalDate createdAt);

}
