package com.restaurant.backend.services.order;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.mappers.OrderDomainDTOMapper;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.OrderService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetOrderByOrderNumberTest {

    @Mock
    private OrderRepository repository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private ItemRepository itemRepository;

    @Spy
    private OrderDomainDTOMapper mapper = new OrderDomainDTOMapper();

    @InjectMocks
    private OrderService service;

    private OrderDomain order;
    private OrderDomain orderWithoutItems;
    private List<OrderItemDomain> orderItems;
    private OrderDTO orderDTO;

    @BeforeEach
    void setUp() {
        orderItems = new ArrayList<>();

        orderItems.add(new OrderItemDomain(1L, 1L, 4L, OrderItemStatus.Ordered));
        orderItems.add(new OrderItemDomain(2L, 1L, 2L, OrderItemStatus.InProgress));
        orderItems.add(new OrderItemDomain(3L, 1L, 8L, OrderItemStatus.Ready));
        orderItems.add(new OrderItemDomain(4L, 1L, 6L, OrderItemStatus.Delivered));
        orderItems.add(new OrderItemDomain(5L, 1L, 12L, OrderItemStatus.Ready));

        orderWithoutItems = new OrderDomain(
                1L,
                2L,
                23L,
                LocalDate.now()
        );

        order = orderWithoutItems;
        order.setItems(orderItems);

        orderDTO = mapper.toDTO(order);
    }

    @Test
    void getOrderByOrderNumber_shouldGetOrder_whenCorrectOrderNumberIsProvided() {
        // Arrange
        Long orderNumber = order.getOrderNumber();

        int status = 200;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order successfully got", orderDTO));

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(orderWithoutItems));

        when(orderItemRepository.findByOrderId(order.getId()))
                .thenReturn(orderItems);

        when(itemRepository.findById(orderItems.get(0).getItemId()))
                .thenReturn(Optional.of(new ItemDomain(
                        1L,
                        "name",
                        10.49,
                        "description",
                        Category.Drink,
                        "subcategory",
                        Status.Visible)
                ));

        // Act
        ResponseEntity<?> actual = service.getOrderByOrderNumber(orderNumber);

        // Assert
        assertEquals(expected.getStatusCode(), actual.getStatusCode());
    }

    @Test
    void getOrderByOrderNumber_shouldReturn404_whenIncorrectOrderNumberIsProvided() {
        // Arrange
        Long orderNumber = 43L;

        int status = 404;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to find Order", null));

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> actual = service.getOrderByOrderNumber(orderNumber);

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void getOrderByOrderNumber_shouldReturn500_whenRepositoryThrowsErrorOnCall1() {
        // Arrange
        Long orderNumber = 43L;

        int status = 500;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to connect to database", null));

        doThrow(new RuntimeException())
                .when(repository)
                .findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class));

        // Act
        ResponseEntity<?> actual = service.getOrderByOrderNumber(orderNumber);

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void getOrderByOrderNumber_shouldReturn500_whenRepositoryThrowsErrorOnCall2() {
        // Arrange
        Long orderNumber = order.getOrderNumber();

        int status = 500;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Failed to connect to database", null));

        when(repository.findOrderByOrderNumberAndCreatedAt(eq(orderNumber), any(LocalDate.class)))
                .thenReturn(Optional.of(orderWithoutItems));

        doThrow(new RuntimeException())
                .when(orderItemRepository)
                .findByOrderId(order.getId());

        // Act
        ResponseEntity<?> actual = service.getOrderByOrderNumber(orderNumber);

        // Assert
        assertEquals(expected, actual);
    }
}
