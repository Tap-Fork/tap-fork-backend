    package com.restaurant.backend.dal.models;

    import com.restaurant.backend.bll.enums.OrderItemStatus;
    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;
    import java.math.BigDecimal;

    import java.util.Date;

    @Entity
    @Table(name = "order_item")
    public class OrderItem {

        @Id
        @Getter
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Getter
        @Setter
        @Column(name = "orderId")
        private Long orderId;

        @Getter
        @Setter
        @Column(name = "itemId")
        private Long itemId;

        @Getter
        @Setter
        @Enumerated(EnumType.ORDINAL)
        private OrderItemStatus status;

        @Getter
        @Setter
        @Column(name = "quantity", nullable = false)
        private Integer quantity;

        @Getter
        @Setter
        @Column(name = "unitPrice", precision = 10, scale = 2, nullable = false)
        private BigDecimal unitPrice;

        @Getter
        @Setter
        @Column(name = "choices", columnDefinition = "TEXT")
        private String choices;

        @Getter
        @Setter
        @Column(name = "removedIngredients", columnDefinition = "TEXT")
        private String removedIngredients;

        public OrderItem() {
        }

        public OrderItem(
                Long id,
                Long orderId,
                Long itemId,
                OrderItemStatus status,
                Integer quantity,
                BigDecimal unitPrice,
                String choices,
                String removedIngredients
        ) {
            this.id = id;
            this.orderId = orderId;
            this.itemId = itemId;
            this.status = status;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.choices = choices;
            this.removedIngredients = removedIngredients;
        }

        public OrderItem(
                Long orderId,
                Long itemId,
                OrderItemStatus status,
                Integer quantity,
                BigDecimal unitPrice,
                String choices,
                String removedIngredients
        ) {
            this.orderId = orderId;
            this.itemId = itemId;
            this.status = status;
            this.quantity = quantity;
            this.unitPrice = unitPrice;
            this.choices = choices;
            this.removedIngredients = removedIngredients;
        }
    }
