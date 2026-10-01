package com.restaurant.backend.controllers;

import com.restaurant.backend.DTOs.ItemDTO;
import com.restaurant.backend.DTOs.requests.CreateItemRequest;
import com.restaurant.backend.DTOs.requests.items.UpdateItemRequest;
import com.restaurant.backend.DTOs.responses.GetItemResponse;
import com.restaurant.backend.enums.Status;
import com.restaurant.backend.services.ItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/V1/items")
public class ItemController {

    private final ItemService itemService;

    public ItemController(ItemService itemService){
        this.itemService = itemService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<?> createItem(@RequestBody CreateItemRequest createItemRequest) {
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

    @GetMapping("/available")
    public ResponseEntity<List<GetItemResponse>> allAvailable() {
        return ResponseEntity.ok(itemService.getAllAvailableItems());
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
