
package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.models.Item;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UpdateItemTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    @Test
    void updateItem_shouldUpdateItem_whenValuesAreValidAndItemExists() {

        // Arrange
        Long id = 1L;

        ItemDomain existing = new ItemDomain(
                id,
                "CheeseBurger",
                3.49,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible,
                null
        );

        Item expected = new Item(
                "CheeseBurger",
                3.99,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible,
                null
        );

        ItemDTO itemDTO = new ItemDTO(expected);

        ArgumentCaptor<ItemDomain> captor =
                ArgumentCaptor.forClass(ItemDomain.class);

        when(itemRepository.findById(id))
                .thenReturn(Optional.of(existing));

        when(itemRepository.save(any(ItemDomain.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        service.UpdateItem(itemDTO, id);

        // Assert
        verify(itemRepository).save(captor.capture());

        ItemDomain actual = captor.getValue();

        assertEquals(expected.getPrice(), actual.getPrice());

        verify(itemRepository).findById(id);
    }

    @Test
    void updateItem_shouldReturn400_whenItemDoesntExist() {

        // Arrange
        Long id = 1L;

        Item item = new Item(
                "CheeseBurger",
                3.99,
                "Very accurate description.",
                Category.Food,
                "Burger",
                Status.Visible,
                null
        );

        ItemDTO itemDTO = new ItemDTO(item);

        when(itemRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> actual =
                service.UpdateItem(itemDTO, id);

        // Assert
        assertEquals(
                HttpStatus.BAD_REQUEST,
                actual.getStatusCode()
        );

        verify(itemRepository).findById(id);

        verify(itemRepository, never()).save(any(ItemDomain.class));
    }
}
