package com.restaurant.backend.services.order;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.services.OrderService;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UpdateOrderStatusTest {

    @Mock
    private OrderRepository repository;
    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private OrderService service;

    private OrderDomain order;

    @BeforeEach
    void setUp() {
        order = new OrderDomain(1L, 2L, 23L, LocalDate.now(),new BigDecimal(1) ,null , OrderItemStatus.Ordered);
    }

    @Test
    void changeStatus_shouldUpdateStatus_whenOrderExists() {
        // Arrange
        Long orderNumber = order.getOrderNumber();
        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(order));

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Ready, orderNumber);

        // Assert
        int status = 200;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order status successfully updated", order));

        assertEquals(expected, actual);
        assertEquals(OrderItemStatus.Ready, order.getStatus());
        verify(repository).save(order);
    }

    @Test
    void changeStatus_shouldSetDelivered_whenOrderIsOrdered() {
        // Arrange
        Long orderNumber = order.getOrderNumber();

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(order));

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Delivered, orderNumber);

        // Assert
        int status = 200;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order status successfully updated", order));

        assertEquals(expected, actual);
        assertEquals(OrderItemStatus.Delivered, order.getStatus());
        verify(repository).save(order);
    }

    @Test
    void changeStatus_shouldReturn200_whenOrderIsAlreadyDelivered() {
        // Arrange
        Long orderNumber = order.getOrderNumber();
        order.setStatus(OrderItemStatus.Delivered);

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(order));

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Delivered, orderNumber);

        // Assert
        int status = 200;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order status successfully updated", order));

        assertEquals(expected, actual);
        assertEquals(OrderItemStatus.Delivered, order.getStatus());
    }

    @Test
    void changeStatus_shouldReturn404_whenOrderDoesNotExist() {
        // Arrange
        Long orderNumber = 43L;

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Ready, orderNumber);

        // Assert
        int status = 404;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to find Order", null));

        assertEquals(expected, actual);
        verify(repository, never()).save(any());
    }

    @Test
    void changeStatus_shouldReturn500_whenFindThrowsError() {
        // Arrange
        Long orderNumber = order.getOrderNumber();

        doThrow(new RuntimeException())
                .when(repository)
                .findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class));

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Ready, orderNumber);

        // Assert
        int status = 500;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to connect to database", null));

        assertEquals(expected, actual);
        verify(repository, never()).save(any());
    }

    @Test
    void changeStatus_shouldReturn500_whenSaveThrowsError() {
        // Arrange
        Long orderNumber = order.getOrderNumber();

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(order));

        doThrow(new RuntimeException())
                .when(repository)
                .save(order);

        // Act
        ResponseEntity<?> actual = service.changeStatus(OrderItemStatus.Ready, orderNumber);

        // Assert
        int status = 500;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to connect to database", null));

        assertEquals(expected, actual);
    }
}
