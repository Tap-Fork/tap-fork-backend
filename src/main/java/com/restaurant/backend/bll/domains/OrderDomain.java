package com.restaurant.backend.bll.domains;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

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

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt, BigDecimal total)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.total = total;
    }

    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt, BigDecimal total)
    {
        this(null, tableId, orderNumber, createdAt, total);
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this(id, tableId, orderNumber, createdAt, null);
    }

    public OrderDomain(Long tableId, Long orderNumber, LocalDate createdAt)
    {
        this(null, tableId, orderNumber, createdAt, null);
    }
}
