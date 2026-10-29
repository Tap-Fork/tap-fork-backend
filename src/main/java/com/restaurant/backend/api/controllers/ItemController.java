package com.restaurant.backend.api.controllers;

import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.api.DTOs.requests.items.CreateItemRequest;
import com.restaurant.backend.api.DTOs.requests.items.UpdateItemRequest;
import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.api.mappers.ItemDomainDTOMapper;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.services.ItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/V1/items")
@CrossOrigin(origins = "http://localhost:5173")
public class ItemController {

    private final ItemService itemService;

    private final ItemDomainDTOMapper itemDomainDTOMapper;

    public ItemController(ItemService itemService, ItemDomainDTOMapper itemDomainDTOMapper) {
        this.itemService = itemService;
        this.itemDomainDTOMapper = itemDomainDTOMapper;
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
                createItemRequest.status(),
                createItemRequest.imageUrl()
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

    @GetMapping("/{id}")
    public ResponseEntity<GetItemResponse> getItemById(
            @PathVariable Long id
    ) {
        ItemDomain item = itemService.getItemById(id);

        GetItemResponse response = itemDomainDTOMapper.ToResponse(item);

        return ResponseEntity.ok(response);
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
                request.status(),
                request.imageUrl()
        );

        return itemService.UpdateItem(dto, id);
    }
}
