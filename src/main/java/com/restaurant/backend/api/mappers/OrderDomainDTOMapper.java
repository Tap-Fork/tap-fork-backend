package com.restaurant.backend.api.mappers;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.OrderItemDTO;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class OrderDomainDTOMapper {

    private final OrderItemDomainDTOMapper orderItemMapper =
            new OrderItemDomainDTOMapper();

    public OrderDomain toDomain(OrderDTO dto) {

        List<OrderItemDomain> items = dto.items() == null
                ? List.of()
                : orderItemMapper.listToDomain(dto.items());

        OrderDomain order = new OrderDomain(
                dto.tableId(),
                dto.orderNumber(),
                dto.createdAt(),
                BigDecimal.ZERO
        );

        order.setItems(items);

        return order;
    }

    public List<OrderDomain> listToDomain(List<OrderDTO> dtos) {
        return dtos.stream()
                .map(this::toDomain)
                .toList();
    }

    public OrderDTO toDTO(OrderDomain domain) {

        List<OrderItemDTO> items = domain.getItems() == null
                ? List.of()
                : orderItemMapper.listToDTO(domain.getItems());

        return new OrderDTO(
                domain.getTableId(),
                domain.getOrderNumber(),
                domain.getCreatedAt(),
                domain.getStatus(),
                items
        );
    }

    public List<OrderDTO> listToDTO(List<OrderDomain> domains) {
        return domains.stream()
                .map(this::toDTO)
                .toList();
    }
}