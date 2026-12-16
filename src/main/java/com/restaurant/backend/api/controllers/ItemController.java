package com.restaurant.backend.api.controllers;

import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.requests.items.CreateItemRequest;
import com.restaurant.backend.api.DTOs.requests.items.UpdateItemRequest;
import com.restaurant.backend.api.DTOs.responses.GetAllItemsResponse;
import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.services.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/V1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService) {
        this.itemService = itemService;
    }

    @PostMapping
    public ResponseEntity<?> createItem(
            @Valid @RequestBody CreateItemRequest createItemRequest) {

        ItemDTO itemDTO = new ItemDTO(
                createItemRequest.name(),
                createItemRequest.price(),
                createItemRequest.description(),
                createItemRequest.category(),
                createItemRequest.subCategory(),
                createItemRequest.status()
        );

        long itemId = itemService.createItem(itemDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(itemId);
    }

    @GetMapping("/available") // for customers
    public ResponseEntity<List<GetItemResponse>> allAvailable() {
        return ResponseEntity.ok(itemService.getAllAvailableItems());
    }

    @GetMapping("/subcategory/{subCategory}")
    public ResponseEntity<List<GetItemResponse>> getItemsBySubCategory(@PathVariable String subCategory){
        return ResponseEntity.ok(itemService.getItemsBySubCategory(subCategory));
    }
    @GetMapping // for employees
    public ResponseEntity<List<GetAllItemsResponse>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/top") // for customers
    public ResponseEntity<List<GetItemResponse>> topItems() {
        return ResponseEntity.ok(itemService.getTopItems());
    }

    @GetMapping("/{id}") // for customers
    public ResponseEntity<?> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> softDeleteItem(@PathVariable Long id)
    {
        return itemService.SoftDeleteItem(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(
            @PathVariable Long id,
            @Valid @RequestBody UpdateItemRequest request) {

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
