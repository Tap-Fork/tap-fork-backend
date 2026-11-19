    package com.restaurant.backend.dal.models;

    import com.restaurant.backend.bll.enums.OrderItemStatus;
    import jakarta.persistence.*;
    import lombok.Getter;
    import lombok.Setter;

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
        @Enumerated(EnumType.STRING)
        private OrderItemStatus status;

        public OrderItem() {
        }

        public OrderItem(
                Long id,
                Long orderId,
                Long itemId,
                OrderItemStatus status
        ) {
            this.id = id;
            this.orderId = orderId;
            this.itemId = itemId;
            this.status = status;
        }

        public OrderItem(
                Long orderId,
                Long itemId,
                OrderItemStatus status
        ) {
            this.orderId = orderId;
            this.itemId = itemId;
            this.status = status;
        }
    }
