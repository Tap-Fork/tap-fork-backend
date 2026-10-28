package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

public class OrderItemDomain {
    @Getter
    @Setter
    private Long id;
    @Getter
    @Setter
    private Long orderId;
    @Getter
    @Setter
    private Long itemId;
    @Getter
    @Setter
    private OrderItemStatus status;

    public OrderItemDomain(Long id, Long orderId, Long itemId, OrderItemStatus status)
    {
        this.id = id;
        this.orderId= orderId;
        this.itemId = itemId;
        this.status = status;
    }

    public OrderItemDomain(Long orderId, Long itemId, OrderItemStatus status)
    {
        this.orderId= orderId;
        this.itemId = itemId;
        this.status = status;
    }
}
