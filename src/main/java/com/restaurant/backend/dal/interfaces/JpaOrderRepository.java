package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.dal.models.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface JpaOrderRepository extends JpaRepository<Order, Long> {
    Optional<Order> findByOrderNumberAndCreatedAt(Long orderNumber, LocalDate createdAt);
}
