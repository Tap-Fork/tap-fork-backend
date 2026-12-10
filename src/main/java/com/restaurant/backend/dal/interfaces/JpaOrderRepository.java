package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.dal.models.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import java.time.LocalDate;

public interface JpaOrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumberAndCreatedAt(Long orderNumber, LocalDate createdAt);

    @Query("""
    SELECT COALESCE(SUM(oi.unitPrice * oi.quantity), 0)
    FROM OrderItem oi
    JOIN Order o ON oi.orderId = o.id
    WHERE o.createdAt >= :startDate
    AND o.createdAt < :endDate
    """)
    BigDecimal calculateRevenueBetweenDates(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );
    Optional<Order> findTopByCreatedAtOrderByOrderNumberDesc(LocalDate createdAt);

    @Query("select distinct o.tableId from Order o where o.createdAt = :date and (o.status <> com.restaurant.backend.bll.enums.OrderItemStatus.Delivered or o.paid = false)")
    List<Long> findActiveTableIds(@Param("date") LocalDate date);

    @Modifying
    @Transactional
    @Query("update Order o set o.paid = true where o.tableId = :tableId and o.createdAt = :date")
    int markTableAsPaid(@Param("tableId") Long tableId, @Param("date") LocalDate date);
}
