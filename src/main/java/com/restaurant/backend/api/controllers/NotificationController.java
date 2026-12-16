package com.restaurant.backend.api.controllers;

import com.restaurant.backend.api.DTOs.OrderNotificationDTO;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class NotificationController {

    @MessageMapping("/notify")
    @SendTo("/topic/notifications")
    public OrderNotificationDTO notify(OrderNotificationDTO notification) {
        return notification;
    }
}