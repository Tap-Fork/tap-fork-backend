package com.restaurant.backend.services.item;

import com.restaurant.backend.api.DTOs.ItemDTO;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CreateItemTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    ItemDTO validItemDTO;

    @BeforeEach
    void setUp() {
        validItemDTO = new ItemDTO(
                "Margherita Pizza",
                12.50,
                "Pizza with mozzarella and basil",
                Category.Food,
                "Pizza",
                Status.Visible
        );
    }
    @Test
    void createItem_ShouldReturnGeneratedId () {
        // Arrange
        ItemDomain savedItem = mock(ItemDomain.class);

        when(savedItem.getId()).thenReturn(1L);
        when(itemRepository.save(any(ItemDomain.class)))
                .thenReturn(savedItem);

        // Act
        Long result = service.createItem(validItemDTO);

        // Assert
        assertEquals(1L, result);

        verify(itemRepository, times(1))
                .save(any(ItemDomain.class));
    }

    @Test
    void createItem_WithNegativePrice_ShouldNotSave() {
        // Arrange
        ItemDTO invalidDTO = new ItemDTO(
                "Pizza",
                -10.00,
                "Pizza with cheese",
                Category.Food,
                "Pizza",
                Status.Visible
        );

        // Act & Assert
        assertThrows(
                IllegalArgumentException.class,
                () -> service.createItem(invalidDTO)
        );

        verify(itemRepository, never())
                .save(any(ItemDomain.class));
    }
}
