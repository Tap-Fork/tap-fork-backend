
package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
import com.restaurant.backend.api.DTOs.ApiMessage;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.exceptions.ItemNotFoundException;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GetItemByIdTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    @Test
    void getItemById_ShouldReturnItem() {
        // Arrange
        ItemDomain expected = new ItemDomain(
                1L,
                "Margherita Pizza",
                12.50,
                "Pizza with cheese",
                Category.Food,
                "Pizza",
                Status.Visible
        );

        when(itemRepository.findById(expected.getId()))
                .thenReturn(Optional.of(expected));

        // Act
        ResponseEntity<?> response =
                service.getItemById(expected.getId());

        // Assert
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());

        GetItemResponse actual =
                (GetItemResponse) response.getBody();

        assertEquals("Margherita Pizza", actual.name());
        assertEquals(12.50, actual.price());
        assertEquals(Category.Food, actual.category());

        verify(itemRepository, times(1))
                .findById(expected.getId());
    }

    @Test
    void getItemById_ShouldReturn404_whenNoItemIsFound() {
        // Arrange
        Long id = 1L;

        when(itemRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act
        ResponseEntity<?> actual = service.getItemById(id);

        // Assert
        assertEquals(404, actual.getStatusCode().value());

        verify(itemRepository, times(1))
                .findById(id);
    }
}
