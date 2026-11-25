package com.restaurant.backend.bll.domains;

import lombok.Getter;
import lombok.Setter;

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
    private Date createdAt;
    @Getter
    @Setter
    private List<OrderItemDomain> items;

    public OrderDomain(Long id, Long tableId, Long orderNumber, Date createdAt, List<OrderItemDomain> items)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.items = items;
    }

    public OrderDomain(Long tableId, Long orderNumber, Date createdAt, List<OrderItemDomain> items)
    {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
        this.items = items;
    }

    public OrderDomain(Long id, Long tableId, Long orderNumber, Date createdAt)
    {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }

    public OrderDomain(Long tableId, Long orderNumber, Date createdAt)
    {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }
}
