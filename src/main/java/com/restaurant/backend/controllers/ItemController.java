package com.restaurant.backend.controllers;

import com.restaurant.backend.DTOs.ItemDTO;
import com.restaurant.backend.DTOs.requests.items.UpdateItemRequest;
import com.restaurant.backend.services.ItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/V1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService)
    {
        this.itemService = itemService;
    }

    @DeleteMapping("/{id}")
    public void SoftDeleteItem(@PathVariable Long id) {
        itemService.SoftDeleteItem(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> UpdateItem(@PathVariable Long id, @RequestBody UpdateItemRequest request)
    {
        ItemDTO dto = new ItemDTO(
                request.name(),
                request.price(),
                request.description(),
                request.category(),
                request.subCategory(),
                request.status()
        );

        return itemService.UpdateItem(dto, id);
    }
}
