
package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.responses.GetItemResponse;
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
import org.springframework.http.HttpStatus;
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
                Status.Visible,
                null
        );

        when(itemRepository.findById(expected.getId()))
                .thenReturn(Optional.of(expected));

        // Act
        ItemDomain actual =
                service.getItemById(expected.getId());

        // Assert
        assertNotNull(actual);

        verify(itemRepository).findById(expected.getId());
    }

    @Test
    void getItemById_ShouldReturn404_whenNoItemIsFound() {

        // Arrange
        Long id = 1L;

        when(itemRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(
                ItemNotFoundException.class,
                () -> service.getItemById(id)
        );
    }
}
