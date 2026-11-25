package com.restaurant.backend.dal.interfaces;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import java.util.List;
import java.util.Optional;

public interface OrderItemRepository {

    Optional<OrderItemDomain> findById(Long id);

    List<OrderItemDomain> findByOrderId(Long orderId);

    OrderItemDomain save(OrderItemDomain orderItem);

    void deleteById(Long id);
}
