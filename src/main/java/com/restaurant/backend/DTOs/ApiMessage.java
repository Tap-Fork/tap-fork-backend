package com.restaurant.backend.DTOs;

public record ApiMessage(
        int status,
        String message,
        Object body
) {
}
