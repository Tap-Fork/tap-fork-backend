package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.responses.orders.GetOrderItemResponse;
import com.restaurant.backend.api.DTOs.responses.orders.GetOrderResponse;
import com.restaurant.backend.api.mappers.OrderDomainDTOMapper;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.exceptions.ItemNotFoundException;
import com.restaurant.backend.bll.exceptions.OrderNotFoundException;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.repositories.OrderRepositoryImpl;
import org.springframework.http.ResponseEntity;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import java.time.LocalDate;

@Service
public class OrderService {

    private final ItemRepository itemRepository;
    private final ObjectMapper objectMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderDomainDTOMapper orderDomainDTOMapper;

    public OrderService(ItemRepository itemRepository, ObjectMapper objectMapper, OrderRepository orderRepository, OrderItemRepository orderItemRepository, OrderDomainDTOMapper orderDomainDTOMapper) {
        this.itemRepository = itemRepository;
        this.objectMapper = objectMapper;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.orderDomainDTOMapper = orderDomainDTOMapper;
    }

    // Method
    public ResponseEntity<?> getOrderByOrderNumber(Long orderNumber) {
        LocalDate today = LocalDate.now();
        OrderDomain order;
        try {
            order = orderRepository.findOrderByOrderNumberAndCreatedAt(orderNumber, LocalDate.now())
                    .orElseThrow(() -> new OrderNotFoundException("Order not found"));
        }
        catch (OrderNotFoundException ex) {
            int status = 404;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to find Order", null));
        }
        catch (Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }

        List<OrderItemDomain> dbItems;
        try {
            dbItems = orderItemRepository.findByOrderId(order.getId());
        }
        catch (Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }
        List<GetOrderItemResponse> items = new ArrayList<>(List.of());
        for (OrderItemDomain dbOrderItem : dbItems) {
            ItemDomain dbItem = getItemById(dbOrderItem.getId());

            items.add(new GetOrderItemResponse(
                    dbOrderItem.getOrderId(),
                    dbOrderItem.getItemId(),
                    dbItem.getName(),
                    dbOrderItem.getStatus(),
                    dbOrderItem.getQuantity(),
                    dbOrderItem.getUnitPrice())
            );
        }

        GetOrderResponse response = new GetOrderResponse(
                order.getTableId(),
                order.getCreatedAt(),
                order.getStatus(),
                items
        );

        int status = 200;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order successfully got", response));
    }

    // Method
    public ResponseEntity<?> changeStatus(OrderItemStatus status, Long orderNumber) {
        OrderDomain order;
        try {
            order = orderRepository.findOrderByOrderNumberAndCreatedAt(orderNumber, LocalDate.now())
                    .orElseThrow(() -> new OrderNotFoundException("Order not found"));
            order.setStatus(status);
            orderRepository.save(order);
        } catch (OrderNotFoundException ex) {
            int code = 404;
            return ResponseEntity
                    .status(code)
                    .body(new ApiMessage(code, "Failed to find Order", null));
        } catch (Exception ex) {
            int code = 500;
            return ResponseEntity
                    .status(code)
                    .body(new ApiMessage(code, "Failed to connect to database", null));
        }

        int code = 200;
        return ResponseEntity
                .status(code)
                .body(new ApiMessage(code, "Order status successfully updated", order));
    }

    public ItemDomain getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ItemNotFoundException("Item " + id + " cannot be found."));
    }

    private String toJson(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(value);
        } catch (JacksonException ex) {
            throw new IllegalArgumentException("Invalid item options", ex);
        }
    }

    private ItemDomain findOrderableItem(Long itemId) {
        ItemDomain menuItem = itemRepository.findById(itemId)
                .orElseThrow(() -> new IllegalArgumentException("Item not found"));

        if (menuItem.getStatus() != Status.Visible) {
            throw new IllegalArgumentException("Item is not available");
        }
        return menuItem;
    }

    @Transactional
    public Long createOrder(OrderDTO dto, List<CreateOrderItem> items) {


        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("An order needs at least one item");
        }

        // Look every item up once: validates availability and fixes the price at order time
        List<OrderItemDomain> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (CreateOrderItem item : items) {
            ItemDomain menuItem = findOrderableItem(item.itemId());
            BigDecimal unitPrice = BigDecimal.valueOf(menuItem.getPrice());

            total = total.add(unitPrice.multiply(BigDecimal.valueOf(item.quantity())));

            orderItems.add(new OrderItemDomain(
                    null,
                    item.itemId(),
                    OrderItemStatus.Ordered,
                    item.quantity(),
                    unitPrice,
                    toJson(item.choices()),
                    toJson(item.removedIngredients())
            ));
        }

        Long orderNumber = orderRepository
                .findLastOrderNumber(dto.createdAt())
                .orElse(0L) + 1;

        OrderDomain saved = orderRepository.save(
                new OrderDomain(dto.tableId(), orderNumber, dto.createdAt(), total)
        );

        for (OrderItemDomain orderItem : orderItems) {
            orderItem.setOrderId(saved.getId());
            orderItemRepository.save(orderItem);
        }

        return saved.getOrderNumber();
    }
}
