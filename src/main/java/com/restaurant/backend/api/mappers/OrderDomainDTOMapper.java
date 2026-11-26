package com.restaurant.backend.api.mappers;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.OrderItemDTO;
import com.restaurant.backend.api.mappers.OrderItemDomainDTOMapper;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;

import java.util.Collections;
import java.util.List;

public class OrderDomainDTOMapper {

    private OrderItemDomainDTOMapper orderItemMapper = new OrderItemDomainDTOMapper();

    public OrderDomain toDomain(OrderDTO dto) {
        List<OrderItemDomain> items = orderItemMapper.listToDomain(dto.items());
        return new OrderDomain(
                dto.tableId(),
                dto.orderNumber(),
                dto.createdAt(),
                items
        );
    }

    public List<OrderDomain> listToDomain(List<OrderDTO> dtos) {
        List<OrderDomain> domains = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderDTO dto : dtos)
        {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public OrderDTO toDTO(OrderDomain domain) {
        List<OrderItemDTO> items = orderItemMapper.listToDTO(domain.getItems());
        return new OrderDTO(
                domain.getTableId(),
                domain.getOrderNumber(),
                domain.getCreatedAt(),
                domain.getStatus(),
                items
        );
    }

    public List<OrderDTO> listToDTO(List<OrderDomain> domains) {
        List<OrderDTO> dtos = new java.util.ArrayList<>(Collections.emptyList());
        for (OrderDomain domain : domains)
        {
            dtos.add(toDTO(domain));
        }
        return dtos;
    }
}
