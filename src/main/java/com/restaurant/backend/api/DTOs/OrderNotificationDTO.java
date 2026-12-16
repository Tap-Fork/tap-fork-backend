package com.restaurant.backend.api.DTOs;


public record OrderNotificationDTO(Long orderNumber, String status, Long tableId) {}