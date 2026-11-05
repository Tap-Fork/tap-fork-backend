package com.restaurant.backend.dal.interfaces;


import com.restaurant.backend.dal.models.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaSubCategoryRepository extends JpaRepository<SubCategory, Long> {
}
