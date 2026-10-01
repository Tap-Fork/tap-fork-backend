package com.restaurant.backend.interfaces;

import com.restaurant.backend.enums.Status;
import com.restaurant.backend.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByStatus(Status status);
}

