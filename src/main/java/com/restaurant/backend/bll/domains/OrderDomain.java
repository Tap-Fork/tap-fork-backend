package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import java.math.BigDecimal;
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
    private BigDecimal total;
    @Getter
    @Setter
    private List<OrderItemDomain> items;
    @Getter
    @Setter
    private OrderItemStatus status;

    // AllArgsConstructor
    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt,BigDecimal total, List<OrderItemDomain> items, OrderItemStatus status)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.total = total;
        this.items = items;
        this.status = status;
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt,BigDecimal total , OrderItemStatus status)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.total = total;
        this.status = status;
    }



    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt, BigDecimal total)
    {
        this(null, tableId, orderNumber, createdAt, total, null,  OrderItemStatus.Ordered);
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this(id, tableId, orderNumber, createdAt, null, null, OrderItemStatus.Ordered);
    }

}
