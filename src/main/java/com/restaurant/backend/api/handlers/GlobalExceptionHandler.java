package com.restaurant.backend.api.handlers;

import com.restaurant.backend.api.DTOs.ApiMessage;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiMessage> handleIllegalArgument(IllegalArgumentException ex) {
        int status = 400;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, ex.getMessage(), null));
    }
}
