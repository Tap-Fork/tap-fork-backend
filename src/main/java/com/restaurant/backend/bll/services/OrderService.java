package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.mappers.OrderDomainDTOMapper;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.exceptions.OrderNotFoundException;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderDomainDTOMapper mapper = new OrderDomainDTOMapper();

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public ResponseEntity<?> getOrderByOrderNumber(Long orderNumber) {
        Date today = new Date();
        OrderDomain order;
        try {
            order = orderRepository.findOrderByOrderNumberAndCreatedAt(orderNumber, today).orElseThrow();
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

        OrderDTO orderDTO = mapper.toDTO(order);
        int status = 200;
        return ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Order successfully got", orderDTO));
    }
}
