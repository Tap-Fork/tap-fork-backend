package com.restaurant.backend.api.mappers;

import com.restaurant.backend.api.DTOs.OrderItemDTO;
import com.restaurant.backend.bll.domains.OrderItemDomain;

import java.util.Collections;
import java.util.List;

public class OrderItemDomainDTOMapper {
    public OrderItemDomain toDomain(OrderItemDTO dto) {
        return new OrderItemDomain(
                dto.orderId(),
                dto.itemId(),
                dto.status(),
                dto.quantity(),
                dto.unitPrice(),
                null,
                null
        );
    }

    public List<OrderItemDomain> listToDomain(List<OrderItemDTO> dtos) {
        List<OrderItemDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderItemDTO dto : dtos)
        {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public OrderItemDTO toDTO(OrderItemDomain domain) {
        return new OrderItemDTO(
                domain.getOrderId(),
                domain.getItemId(),
                domain.getStatus(),
                domain.getQuantity(),
                domain.getUnitPrice()
        );
    }

    public List<OrderItemDTO> listToDTO(List<OrderItemDomain> domains) {
        List<OrderItemDTO> dtos = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderItemDomain domain : domains)
        {
            dtos.add(toDTO(domain));
        }
        return dtos;
    }
}
