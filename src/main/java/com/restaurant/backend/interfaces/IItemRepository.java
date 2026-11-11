package com.restaurant.backend.interfaces;

import com.restaurant.backend.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IItemRepository extends JpaRepository<Item, Long> {
}

