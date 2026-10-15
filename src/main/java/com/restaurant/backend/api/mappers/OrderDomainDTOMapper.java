package com.restaurant.backend.api.mappers;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.bll.domains.OrderDomain;

import java.util.Collections;
import java.util.List;

public class OrderDomainDTOMapper {
    public OrderDomain toDomain(OrderDTO dto) {
        return new OrderDomain(
                dto.id(),
                dto.tableId(),
                dto.orderNumber(),
                dto.createdAt()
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
        return new OrderDTO(
                domain.getId(),
                domain.getTableId(),
                domain.getOrderNumber(),
                domain.getCreatedAt()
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
