package com.restaurant.backend.api.controllers;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.bll.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.OrderItemDTO;
import com.restaurant.backend.api.DTOs.requests.items.CreateItemRequest;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrder;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/V1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }
        
    @GetMapping("/{orderNumber}")
    public ResponseEntity<?> getOrderByOrderNumber(@PathVariable Long orderNumber) {
        return orderService.getOrderByOrderNumber(orderNumber);
    }

    @PostMapping
    public ResponseEntity<Long> placeOrder(@Valid @RequestBody CreateOrder createOrder) {

        OrderDTO orderDTO = new OrderDTO(
                createOrder.tableId(),
                createOrder.orderNumber(),
                LocalDate.now(),
                OrderItemStatus.Ordered
        );

        Long orderId = orderService.createOrder(orderDTO, createOrder.items());

        return ResponseEntity.status(HttpStatus.CREATED).body(orderId);
    }

    // Method
    @PatchMapping("/{orderNumber}/status")
    public ResponseEntity<?> editOrderStatus(@PathVariable Long orderNumber, @RequestParam OrderItemStatus orderItemStatus) {
        return orderService.changeStatus(orderItemStatus, orderNumber);
    }
}
