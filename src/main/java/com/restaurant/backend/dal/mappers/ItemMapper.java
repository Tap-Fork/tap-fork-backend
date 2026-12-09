package com.restaurant.backend.dal.mappers;

import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
public class ItemMapper {


    public ItemDomain ToDomain(Item entity) {

        return new ItemDomain(
                entity.getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getDescription(),
                entity.getCategory(),
                entity.getSubCategory(),
                entity.getStatus(),
                entity.getTotalOrdered()
        );
    }

    public Item ToEntity(ItemDomain domain) {

        return new Item(
                domain.getId(),
                domain.getName(),
                domain.getPrice(),
                domain.getDescription(),
                domain.getCategory(),
                domain.getSubCategory(),
                domain.getStatus(),
                domain.getTotalOrdered()
        );
    }
}
