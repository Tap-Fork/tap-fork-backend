package com.restaurant.backend.api.controllers;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/V1/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {
}
