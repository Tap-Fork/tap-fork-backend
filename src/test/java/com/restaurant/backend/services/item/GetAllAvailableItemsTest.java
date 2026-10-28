package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GetAllAvailableItemsTest

{
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    @Test
    void getAllAvailableItems_ShouldReturnVisibleItems() {
        // Arrange
        ItemDomain item = mock(ItemDomain.class);

        when(item.getName()).thenReturn("Margherita Pizza");
        when(item.getPrice()).thenReturn(12.50);
        when(item.getDescription()).thenReturn("Pizza with cheese");
        when(item.getCategory()).thenReturn(Category.Food);
        when(item.getStatus()).thenReturn(Status.Visible);

        when(itemRepository.findByStatus(Status.Visible))
                .thenReturn(List.of(item));

        // Act
        List<GetItemResponse> result =
                service.getAllAvailableItems();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Margherita Pizza", result.getFirst().name());
        assertEquals(12.50, result.getFirst().price());
        assertEquals(Category.Food, result.getFirst().category());

        verify(itemRepository, times(1))
                .findByStatus(Status.Visible);
    }

    @Test
    void getAllAvailableItems_WhenNoItems_ShouldReturnEmptyList() {
        // Arrange
        when(itemRepository.findByStatus(Status.Visible))
                .thenReturn(List.of());

        // Act
        List<GetItemResponse> result =
                service.getAllAvailableItems();

        // Assert
        assertTrue(result.isEmpty());

        verify(itemRepository, times(1))
                .findByStatus(Status.Visible);
    }
}
