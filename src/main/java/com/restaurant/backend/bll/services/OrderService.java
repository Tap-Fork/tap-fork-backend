package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrder;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.dal.interfaces.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Service;
import com.restaurant.backend.api.DTOs.ApiMessage;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    private void validateOrder(OrderDTO orderdto) {
        if (orderdto.tableId() == null || orderdto.tableId() < 0) {
            throw new IllegalArgumentException("Invalid Table ID");
        }

        if (orderdto.orderNumber() == null ||orderdto.orderNumber() < 0) {
            throw new IllegalArgumentException("Invalid Order Number");
        }

        if (orderdto.createdAt() == null) {
            throw new IllegalArgumentException("Price cannot be empty or lower than 0");
        }
    }

    @Transactional
    public Long createOrder(OrderDTO dto, List<CreateOrderItem> items) {

        validateOrder(dto);

        OrderDomain saved = orderRepository.save(new OrderDomain(
                dto.tableId(),
                dto.orderNumber(),
                LocalDate.now()
        ));

        for (CreateOrderItem item : items) {
            orderItemRepository.save(new OrderItemDomain(
                    saved.getId(),
                    item.itemId(),
                    OrderItemStatus.Ordered
            ));
        }
        return saved.getId();
    }

    public Long createOrderItem(Long orderId, CreateOrderItem dto) {

        OrderItemDomain orderItemDomain = new OrderItemDomain(
                orderId,
                dto.itemId(),
                OrderItemStatus.Ordered
        );

        orderItemRepository.save(orderItemDomain);

        return orderItemDomain.getId();
    }
}
