package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class ItemMapper {

    private final SubCategoryMapper subCategoryMapper;

    public ItemMapper(SubCategoryMapper subCategoryMapper) {
        this.subCategoryMapper = subCategoryMapper;
    }

    public ItemDomain ToDomain(Item entity) {

        return new ItemDomain(
                entity.getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getDescription(),
                entity.getCategory(),
                subCategoryMapper.ToDomain(entity.getSubCategory()),
                entity.getStatus()
        );
    }

    public Item ToEntity(ItemDomain domain) {

        return new Item(
                domain.getId(),
                domain.getName(),
                domain.getPrice(),
                domain.getDescription(),
                domain.getCategory(),
                domain.getStatus(),
                subCategoryMapper.ToEntity(domain.getSubCategory())
                );
    }
}
