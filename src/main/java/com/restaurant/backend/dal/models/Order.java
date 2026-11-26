package com.restaurant.backend.dal.models;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders")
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
    private BigDecimal total;

    @Getter
    @Setter
    @Enumerated(EnumType.STRING)
    private OrderItemStatus status = OrderItemStatus.Ordered;

    // NoArgsConstructor
    public Order() {
    }

    // AllArgsConstructor
    public Order(
            Long id,
            Long tableId,
            Long orderNumber,
            LocalDate createdAt,
            OrderItemStatus status,
            BigDecimal total
    ) {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.status = status;
        this.total = total;
    }

    // Constructor
    public Order(
            Long tableId,
            Long orderNumber,
            LocalDate createdAt
    ) {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }
}
