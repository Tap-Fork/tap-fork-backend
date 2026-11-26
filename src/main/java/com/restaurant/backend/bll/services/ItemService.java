package com.restaurant.backend.bll.services;

import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.api.DTOs.responses.GetAllItemsResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.exceptions.ItemNotFoundException;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.models.Item;
import org.springframework.stereotype.Service;
import com.restaurant.backend.api.DTOs.ApiMessage;
import org.springframework.http.ResponseEntity;
import java.util.List;

@Service
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository) {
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
    public Long createItem(ItemDTO dto) {
        validateItem(dto);

        ItemDomain item = new ItemDomain(
                dto.name(),
                dto.price(),
                dto.description(),
                dto.category(),
                dto.subCategory(),
                dto.status()
        );

        ItemDomain savedItem = itemRepository.save(item);
        return savedItem.getId();
    }

    public List<GetItemResponse> getAllAvailableItems() {
        return itemRepository.findByStatus(Status.Visible)
                .stream()
                .map(item -> new GetItemResponse(
                        item.getName(),
                        item.getPrice(),
                        item.getDescription(),
                        item.getCategory(),
                        item.getStatus()
                ))
                .toList();
    }

    public List<GetAllItemsResponse> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .filter(item -> item.getStatus() != Status.Archived)
                .map(item -> new GetAllItemsResponse(
                        item.getId(),
                        item.getName(),
                        item.getPrice(),
                        item.getDescription(),
                        item.getCategory(),
                        item.getSubCategory(),
                        item.getStatus()
                ))
                .toList();
    }

    public ItemDomain getItemById(Long id) {
        return itemRepository.findById(id).orElseThrow(() ->
                new ItemNotFoundException("Item not found."));
    }

    public ResponseEntity<?> SoftDeleteItem(Long id) {
        ItemDomain item;

        try {
            item = itemRepository.findById(id).orElseThrow();
        }
        catch(Exception ex) {
            int status = 500;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Failed to connect to database", null));
        }

        item.setStatus(Status.Archived);

       try {
           itemRepository.save(item);
       }
       catch(Exception ex) {
           int status = 500;
           return ResponseEntity
                   .status(status)
                   .body(new ApiMessage(status, "Failed to connect to database", null));
       }

       int status = 200;
       return ResponseEntity
               .status(status)
               .body(new ApiMessage(status, "Item successfully archived", null));
    }

    public ResponseEntity<?> UpdateItem(ItemDTO dto, Long id) {
        validateItem(dto);
        if (!itemRepository.existsById(id)) {
            int status = 400;
            return ResponseEntity
                    .status(status)
                    .body(new ApiMessage(status, "Item doesn't exists.", null));
        }

        ItemDomain item = new ItemDomain(
                id,
                dto.name(),
                dto.price(),
                dto.description(),
                dto.category(),
                dto.subCategory(),
                dto.status()
        );

        itemRepository.save(item);

        int status = 200;
        return ResponseEntity
                .status(200)
                .body(new ApiMessage(status, "Item successfully updated.", null));
    }
}
