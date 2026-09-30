package com.restaurant.backend.services;

import com.restaurant.backend.DTOs.ItemDTO;
import com.restaurant.backend.DTOs.requests.CreateItemRequest;
import com.restaurant.backend.DTOs.requests.items.UpdateItemRequest;
import com.restaurant.backend.interfaces.IItemRepository;
import com.restaurant.backend.models.Item;

public class ItemService {

    private final IItemRepository itemRepository;

    public ItemService(IItemRepository itemRepository) {
        this.itemRepository = itemRepository;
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
    public void CreateItem(CreateItemRequest dto) {
        validateItem(dto);

        Item item = new Item(
                dto.name(),
                dto.price(),
                dto.description(),
                dto.category(),
                dto.status()
        );

        itemRepository.save(item);
    }

    public void UpdateItem(ItemDTO dto) {
        
    }
}
