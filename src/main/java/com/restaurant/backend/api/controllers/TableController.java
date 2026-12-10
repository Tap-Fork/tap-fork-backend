package com.restaurant.backend.api.controllers;

import com.restaurant.backend.bll.services.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/V1/tables")
public class TableController {
    private final OrderService orderService;

    public TableController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping("/active")
    public ResponseEntity<?> getActiveTables() {
        return orderService.getActiveTables();
    }

    @PatchMapping("/{tableId}/paid")
    public ResponseEntity<?> payTable(@PathVariable Long tableId) {
        return orderService.payTable(tableId);
    }
}
