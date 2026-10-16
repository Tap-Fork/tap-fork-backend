package com.restaurant.backend.bll.domains;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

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
