package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.mappers.OrderDomainDTOMapper;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.exceptions.OrderNotFoundException;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderDomainDTOMapper mapper = new OrderDomainDTOMapper();

    // Constructor
    public OrderService(OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
    }

    // Method
    public ResponseEntity<?> getOrderByOrderNumber(Long orderNumber) {
        Date today = new Date();
        OrderDomain order;
        try {
            order = orderRepository.findOrderByOrderNumberAndCreatedAt(orderNumber, today)
                    .orElseThrow(() -> new OrderNotFoundException("Order not found"));
        }
        catch (OrderNotFoundException ex) {
            int status = 404;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to find Order", null));
        }
        catch (Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }

        List<OrderItemDomain> items;
        try {
            items = orderItemRepository.findByOrderId(order.getId());
        }
        catch (Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }
        order.setItems(items);
        
        OrderDTO orderDTO = mapper.toDTO(order);
        int status = 200;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order successfully got", orderDTO));
    }
}
