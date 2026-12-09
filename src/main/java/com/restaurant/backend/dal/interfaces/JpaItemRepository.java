package com.restaurant.backend.dal.interfaces;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.models.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface JpaItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByStatus(Status status);

    boolean existsById(Long id);

    List<Item> findDistinctBySubCategory(String subCategory);

    List<Item> findTop5ByStatusOrderByTotalOrderedDesc(Status status);

    @Modifying
    @Query("update Item i set i.totalOrdered = i.totalOrdered + :qty where i.id = :id")
    void incrementTotalOrdered(@Param("id") Long id, @Param("qty") int qty);
}