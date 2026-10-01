package com.restaurant.backend.services;

import com.restaurant.backend.DTOs.ItemDTO;
import com.restaurant.backend.interfaces.IItemRepository;
import com.restaurant.backend.interfaces.ISubCategoryRepository;
import com.restaurant.backend.models.Item;
import com.restaurant.backend.models.SubCategory;
import org.springframework.stereotype.Service;

@Service
public class ItemService {

    private final IItemRepository itemRepository;
    private final ISubCategoryRepository subCategoryRepository;


    public ItemService(IItemRepository itemRepository, ISubCategoryRepository subCategoryRepository) {
        this.itemRepository = itemRepository;
        this.subCategoryRepository = subCategoryRepository;

    }

    private void validateItem(ItemDTO dto) {
        if (dto.name() == null || dto.name().isBlank()) {
            throw new IllegalArgumentException("Item name cannot be empty");
        }

        if (dto.description() == null || dto.description().isBlank()) {
            throw new IllegalArgumentException("Item description cannot be empty");
        }

        if (dto.price() == null || dto.price() < 0) {
            throw new IllegalArgumentException("Price cannot be empty or lower than 0");
        }

        if (dto.status() == null) {
            throw new IllegalArgumentException("Status cannot be empty");
        }

        if (dto.category() == null) {
            throw new IllegalArgumentException("Category cannot be empty");
        }

    }
    public Long createItem(ItemDTO dto) {
        validateItem(dto);

        SubCategory subCategory = subCategoryRepository
                .findById(dto.subCategoryId())
                .orElseThrow(() ->
                        new IllegalArgumentException("Subcategory not found"));

        Item item = new Item(
                dto.name(),
                dto.price(),
                dto.description(),
                dto.category(),
                dto.status(),
                subCategory
        );


        itemRepository.save(item);

        return item.getId();

    }
}
