package com.restaurant.backend.api.handlers;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.bll.exceptions.ItemNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationErrors(
            MethodArgumentNotValidException exception)
    {
        List<String> errors = exception.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .toList();

        int status = 400;

        return ResponseEntity
                .status(status)
                .body(new ApiMessage(
                        status,
                        "Validation failed.",
                        errors
                ));
    }

    @ExceptionHandler(ItemNotFoundException.class)
    public ResponseEntity<?> handleNotFound(ItemNotFoundException ex) {
        return ResponseEntity
                .status(404)
                .body(ex);
    }
}
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiMessage> handleIllegalArgument(IllegalArgumentException ex) {
        int status = 400;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, ex.getMessage(), null));
    }
}
