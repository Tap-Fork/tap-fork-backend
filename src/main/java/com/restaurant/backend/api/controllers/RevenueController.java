package com.restaurant.backend.api.controllers;

import com.restaurant.backend.bll.enums.RevenuePeriod;
import com.restaurant.backend.bll.services.RevenueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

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
}
