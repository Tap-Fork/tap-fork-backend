package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.JpaItemRepository;
import com.restaurant.backend.dal.models.Item;
import com.restaurant.backend.bll.services.ItemService;
import jakarta.validation.constraints.AssertFalse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateItemTest {

    @Mock
    ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    @Test
    void updateItem_shouldUpdateItem_whenValuesAreValidAndItemExists()
    {
        // Arrange
        Long id = 1L;
        Item existing = new Item(
                "CheeseBurger",
                3.49,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible);
        Item expected = new Item(
                "CheeseBurger",
                3.99,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible
        );
        ItemDTO ItemDTO = new ItemDTO(expected);
        ArgumentCaptor<ItemDomain> captor = ArgumentCaptor.forClass(ItemDomain.class);

        when(itemRepository.existsById(id))
                .thenReturn(true);

        when(itemRepository.save(any(ItemDomain.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        service.UpdateItem(ItemDTO, id);

        // Assert
        verify(itemRepository).save(captor.capture());

        ItemDomain actual = captor.getValue();

        assertEquals(expected.getPrice(), actual.getPrice());
    }

    @Test
    void updateItem_shouldReturn400_whenItemDoesntExist()
    {
        // Arrange
        int status = 400;
        ResponseEntity<?> expected = ResponseEntity
                .status(status)
                .body(new ApiMessage(status, "Item doesn't exists.", null));

        Long id = 1L;
        Item item = new Item(
                "CheeseBurger",
                3.99,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible
        );
        ItemDTO ItemDTO = new ItemDTO(item);
        ArgumentCaptor<ItemDomain> captor = ArgumentCaptor.forClass(ItemDomain.class);

        when(itemRepository.existsById(id))
                .thenReturn(false);

        // Act
        ResponseEntity<?> actual = service.UpdateItem(ItemDTO, id);

        // Assert
        assertEquals(expected.getStatusCode(), actual.getStatusCode());
    }
}