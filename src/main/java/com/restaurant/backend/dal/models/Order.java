package com.restaurant.backend.dal.models;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Table(name = "order")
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
    private Date createdAt;

    public Order() {
    }

    public Order(
            Long id,
            Long tableId,
            Long orderNumber,
            Date createdAt
    ) {
        this.id = id;
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }

    public Order(
            Long tableId,
            Long orderNumber,
            Date createdAt
    ) {
        this.tableId = tableId;
        this.orderNumber = orderNumber;
        this.createdAt = createdAt;
    }
}
