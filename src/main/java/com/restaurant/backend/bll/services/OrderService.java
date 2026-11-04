package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.dal.interfaces.*;
import org.springframework.stereotype.Service;
import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Service;
import com.restaurant.backend.api.DTOs.ApiMessage;
import org.springframework.http.ResponseEntity;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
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

    public Long createOrder(OrderDTO orderdto) {
        validateOrder(orderdto);

        OrderDomain order = new OrderDomain(
                orderdto.tableId(),
                orderdto.orderNumber(),
                orderdto.createdAt()
        );

        orderRepository.save(order);

        return order.getId();

    }
}
