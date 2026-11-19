package com.restaurant.backend.api.controllers;

import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.bll.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/V1/orders")
public class OrderController {
    private final OrderService service;

    // Constructor
    public OrderController(OrderService service) {
        this.service = service;
    }

    // Method
    @GetMapping("/{orderNumber}")
    public ResponseEntity<?> getOrderByOrderNumber(@PathVariable Long orderNumber) {
        return service.getOrderByOrderNumber(orderNumber);
    }

    // Method
    @PatchMapping("/{orderNumber}/status")
    public ResponseEntity<?> editOrderStatus(@PathVariable Long orderNumber, @RequestParam OrderItemStatus orderItemStatus) {
        return service.changeStatus(orderItemStatus, orderNumber);
    }
}
