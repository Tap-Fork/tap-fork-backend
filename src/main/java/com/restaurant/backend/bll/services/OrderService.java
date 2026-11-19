package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final ItemRepository itemRepository;
    private final ObjectMapper objectMapper;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(ItemRepository itemRepository, ObjectMapper objectMapper, OrderRepository orderRepository, OrderItemRepository orderItemRepository) {
        this.itemRepository = itemRepository;
        this.objectMapper = objectMapper;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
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

    public Long createOrderItem(Long orderId, CreateOrderItem dto) {

        ItemDomain menuItem = findOrderableItem(dto.itemId());

        OrderItemDomain saved = orderItemRepository.save(new OrderItemDomain(
                orderId,
                dto.itemId(),
                OrderItemStatus.Ordered,
                dto.quantity(),
                BigDecimal.valueOf(menuItem.getPrice()),
                toJson(dto.choices()),
                toJson(dto.removedIngredients())
        ));

        return saved.getId();
    }
}
