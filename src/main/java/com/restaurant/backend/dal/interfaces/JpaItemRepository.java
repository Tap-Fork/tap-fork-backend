package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByStatus(Status status);

    boolean existsById(Long id);

    List<Item> findDistinctBySubCategory(String subCategory);

}