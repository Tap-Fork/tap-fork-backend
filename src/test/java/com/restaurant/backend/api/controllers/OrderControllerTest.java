package com.restaurant.backend.api.controllers;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import com.restaurant.backend.api.controllers.OrderController;
import com.restaurant.backend.bll.services.OrderService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderService orderService;

    @Test
    void placeOrder_shouldReturn201WithOrderId_whenRequestIsValid() throws Exception
    {
        // Arrange
        String body = """
                {
                  "tableId": 4,
                  "orderNumber": 1023,
                  "items": [ { "itemId": 12 }, { "itemId": 7 } ]
                }
                """;

        when(orderService.createOrder(any(OrderDTO.class), anyList()))
                .thenReturn(42L);

        // Act + Assert
        mockMvc.perform(post("/api/V1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isCreated())
                .andExpect(content().string("42"));
    }

    @Test
    @SuppressWarnings("unchecked")
    void placeOrder_shouldPassOrderAndItemsToService() throws Exception
    {
        // Arrange
        String body = """
                {
                  "tableId": 4,
                  "orderNumber": 1023,
                  "items": [ { "itemId": 12 }, { "itemId": 7 } ]
                }
                """;
        ArgumentCaptor<OrderDTO> orderCaptor = ArgumentCaptor.forClass(OrderDTO.class);
        ArgumentCaptor<List<CreateOrderItem>> itemsCaptor = ArgumentCaptor.forClass(List.class);

        when(orderService.createOrder(any(OrderDTO.class), anyList()))
                .thenReturn(42L);

        // Act
        mockMvc.perform(post("/api/V1/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));

        // Assert
        verify(orderService).createOrder(orderCaptor.capture(), itemsCaptor.capture());

        OrderDTO order = orderCaptor.getValue();
        assertEquals(4L, order.tableId());
        assertEquals(1023L, order.orderNumber());
        assertEquals(LocalDate.now(), order.createdAt());

        assertEquals(List.of(12L, 7L),
                itemsCaptor.getValue().stream().map(CreateOrderItem::itemId).toList());
    }

    @Test
    void placeOrder_shouldReturn400_whenItemsListIsEmpty() throws Exception
    {
        String body = """
                { "tableId": 4, "orderNumber": 1023, "items": [] }
                """;

        mockMvc.perform(post("/api/V1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }

    @Test
    void placeOrder_shouldReturn400_whenItemsAreMissing() throws Exception
    {
        String body = """
                { "tableId": 4, "orderNumber": 1023 }
                """;

        mockMvc.perform(post("/api/V1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }

    @Test
    void placeOrder_shouldReturn400_whenAnItemHasNoItemId() throws Exception
    {
        String body = """
                {
                  "tableId": 4,
                  "orderNumber": 1023,
                  "items": [ { "itemId": 12 }, { } ]
                }
                """;

        mockMvc.perform(post("/api/V1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }

    @Test
    void placeOrder_shouldReturn400_whenTableIdIsMissing() throws Exception
    {
        String body = """
                { "orderNumber": 1023, "items": [ { "itemId": 12 } ] }
                """;

        mockMvc.perform(post("/api/V1/orders")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());

        verifyNoInteractions(orderService);
    }
}
