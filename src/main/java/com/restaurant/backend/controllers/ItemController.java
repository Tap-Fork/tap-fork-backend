package com.restaurant.backend.controllers;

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

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@PathVariable Long id, @RequestBody UpdateItemRequest request)
    {
        return itemService.updateItem();
    }
}
