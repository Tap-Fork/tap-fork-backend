package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

public class OrderDomain {
    @Getter
    @Setter
    private Long id;

    @Getter
    @Setter
    private Long tableId;

    @Getter
    @Setter
    private Long orderNumber;

    @Getter
    @Setter
    private LocalDate createdAt;

    @Getter
    @Setter
    private List<OrderItemDomain> items;

    @Getter
    @Setter
    private OrderItemStatus status;

    // AllArgsConstructor
    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt, List<OrderItemDomain> items, OrderItemStatus status)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.items = items;
        this.status = status;
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt, OrderItemStatus status)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.status = status;
    }

    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt, List<OrderItemDomain> items)
    {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.items = items;
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }

    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }
}
