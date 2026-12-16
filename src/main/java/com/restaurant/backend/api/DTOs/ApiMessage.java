package com.restaurant.backend.api.DTOs;

public record ApiMessage(
        int status,
        String message,
        Object body
) {
}
