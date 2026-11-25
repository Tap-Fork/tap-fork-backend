package com.restaurant.backend.bll.domains;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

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
    @Getter
    @Setter
    private Integer quantity;
    @Getter
    @Setter
    private BigDecimal unitPrice;
    /** JSON-serialised Map&lt;String, String&gt; */
    @Getter
    @Setter
    private String choices;
    /** JSON-serialised List&lt;String&gt; */
    @Getter
    @Setter
    private String removedIngredients;

    public OrderItemDomain(Long id, Long orderId, Long itemId, OrderItemStatus status, Integer quantity, BigDecimal unitPrice, String choices, String removedIngredients)
    {
        this.id = id;
        this.orderId = orderId;
        this.itemId = itemId;
        this.status = status;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.choices = choices;
        this.removedIngredients = removedIngredients;
    }

    public OrderItemDomain(Long orderId, Long itemId, OrderItemStatus status, Integer quantity, BigDecimal unitPrice, String choices, String removedIngredients)
    {
        this(null, orderId, itemId, status, quantity, unitPrice, choices, removedIngredients);
    }
}
