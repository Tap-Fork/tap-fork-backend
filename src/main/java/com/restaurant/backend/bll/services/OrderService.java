package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.mappers.OrderDomainDTOMapper;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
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

        List<OrderItemDomain> items;
        try {
            items = orderItemRepository.findByOrderId(order.getId());
        }
        catch (Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }
        order.setItems(items);
        
        OrderDTO orderDTO = orderDomainDTOMapper.toDTO(order);
        int status = 200;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order successfully got", orderDTO));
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
    
    private void validateOrder(OrderDTO orderdto) {
        if (orderdto.tableId() == null || orderdto.tableId() < 0) {
            throw new IllegalArgumentException("Invalid Table ID");
        }

        if (orderdto.orderNumber() != null && orderdto.orderNumber() < 0) {
            throw new IllegalArgumentException("Invalid Order Number");
        }

        if (orderdto.createdAt() == null) {
            throw new IllegalArgumentException("Created date cannot be empty");
        }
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

        validateOrder(dto);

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

        Long orderNumber = dto.orderNumber() != null
                ? dto.orderNumber()
                : orderRepository.findLastOrderNumber(dto.createdAt()).orElse(0L) + 1;

        OrderDomain saved = orderRepository.save(
                new OrderDomain(dto.tableId(), orderNumber, dto.createdAt(), total)
        );

        for (OrderItemDomain orderItem : orderItems) {
            orderItem.setOrderId(saved.getId());
            orderItemRepository.save(orderItem);
        }

        return saved.getId();
    }

    public ResponseEntity<?> getActiveTables() {
        List<Long> tableIds;
        try {
            tableIds = orderRepository.findActiveTableIds(LocalDate.now());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiMessage(500, "Failed to connect to database", null));
        }
        return ResponseEntity.status(200).body(tableIds);
    }

    public ResponseEntity<?> payTable(Long tableId) {
        int tablesPaid;
        try {
            tablesPaid = orderRepository.markTableAsPaid(tableId, LocalDate.now());
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiMessage(500, "Failed to connect to database", null));
        }

        if (tablesPaid == 0) {
            return ResponseEntity.status(404).body(new ApiMessage(404, "Failed to find table", null));
        }
        return ResponseEntity.status(200).body(new ApiMessage(200, "Table successfully paid", null));
    }
}
