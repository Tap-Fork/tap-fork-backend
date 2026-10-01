package com.restaurant.backend.services.item;

import com.restaurant.backend.DTOs.ItemDTO;
import com.restaurant.backend.enums.Category;
import com.restaurant.backend.enums.Status;
import com.restaurant.backend.interfaces.IItemRepository;
import com.restaurant.backend.models.Item;
import com.restaurant.backend.services.ItemService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UpdateItemTest {

    @Mock
    private IItemRepository repo;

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
        ArgumentCaptor<Item> captor = ArgumentCaptor.forClass(Item.class);

        when(repo.existsById(id))
                .thenReturn(true);

        when(repo.save(any(Item.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        service.UpdateItem(ItemDTO, id);

        // Assert
        verify(repo).save(captor.capture());

        Item actual = captor.getValue();

        assertEquals(expected.getPrice(), actual.getPrice());
    }
}