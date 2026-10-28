package com.restaurant.backend.dal.mappers;


import com.restaurant.backend.bll.domains.SubCategoryDomain;
import com.restaurant.backend.dal.models.SubCategory;
import org.springframework.stereotype.Component;

@Component
public class SubCategoryMapper {

    public SubCategoryDomain ToDomain(SubCategory entity) {

        return new SubCategoryDomain(entity.getId(), entity.getName());

    }

    public SubCategory ToEntity(SubCategoryDomain domain) {

        return new SubCategory(domain.getName() );
    }
}
