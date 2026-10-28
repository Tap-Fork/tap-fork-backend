package com.restaurant.backend.dal.repositories;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.JpaOrderItemRepository;
import com.restaurant.backend.dal.mappers.OrderItemMapper;
import com.restaurant.backend.dal.models.OrderItem;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class OrderItemRepositoryImpl implements OrderItemRepository {
}
