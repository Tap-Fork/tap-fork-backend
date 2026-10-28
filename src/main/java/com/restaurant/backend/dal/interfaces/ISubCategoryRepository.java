package com.restaurant.backend.dal.interfaces;


import com.restaurant.backend.models.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISubCategoryRepository extends JpaRepository<SubCategory, Long> {
}
