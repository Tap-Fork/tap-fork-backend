package com.restaurant.backend.api.controllers;

import com.restaurant.backend.api.DTOs.requests.revenue.GetTargetRevenueRequest;
import com.restaurant.backend.api.DTOs.requests.revenue.PutTargetRevenueRequest;
import com.restaurant.backend.bll.enums.RevenuePeriod;
import com.restaurant.backend.bll.services.RevenueService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/v1/revenue")
public class RevenueController {

    private final RevenueService revenueService;

    public RevenueController(RevenueService revenueService) {
        this.revenueService = revenueService;
    }

    @GetMapping
    public ResponseEntity<BigDecimal> getRevenue(
            @RequestParam RevenuePeriod period
    ) {
        return ResponseEntity.ok(
                revenueService.calculateRevenue(period)
        );
    }

    @GetMapping("/target")
    public ResponseEntity<BigDecimal> getTargetRevenue(@Valid @RequestBody GetTargetRevenueRequest request) {
        BigDecimal response = revenueService.getTargetRevenue(request.restaurantId());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/target")
    public ResponseEntity<Void> updateTargetRevenue(@Valid @RequestBody PutTargetRevenueRequest request) {
        revenueService.updateTargetRevenue(request.restaurantId(), request.targetRevenue());
        return ResponseEntity.ok().build();
    }
}
