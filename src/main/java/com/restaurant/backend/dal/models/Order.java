package com.restaurant.backend.dal.models;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    @Id
    @Getter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "tableId")
    private Long tableId;

    @Getter
    @Setter
    @Column(name = "orderNumber")
    private Long orderNumber;

    @Getter
    @Setter
    @Column(name = "createdAt")
    private LocalDate createdAt;

    @Getter
    @Setter
    @Column(name = "total", precision = 10, scale = 2, nullable = false)
    @ColumnDefault("0")
    private BigDecimal total;

    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    private OrderItemStatus status = OrderItemStatus.Ordered;

    @Getter
    @Setter
    @Column(name = "paid", nullable = false)
    @ColumnDefault("false")
    private boolean paid = false;
}
