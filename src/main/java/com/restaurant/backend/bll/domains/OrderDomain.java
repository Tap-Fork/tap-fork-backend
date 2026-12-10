package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

import java.math.BigDecimal;
import java.util.List;

@AllArgsConstructor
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

    @Getter
    @Setter
    private boolean paid;

    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt, BigDecimal total)
    {
        this(null, tableId, orderNumber, createdAt, total, null,  OrderItemStatus.Ordered, false);
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this(id, tableId, orderNumber, createdAt, null, null, OrderItemStatus.Ordered, false);
    }

}
