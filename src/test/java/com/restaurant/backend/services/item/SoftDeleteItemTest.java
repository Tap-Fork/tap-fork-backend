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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SoftDeleteItemTest {
    
    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService service;

    private ItemDomain item;

    @BeforeEach
    void setUp() {
        item = new ItemDomain(
                "Pizza",
                12.50,
                "Margherita pizza",
                null,
                null,
                Status.Visible
        );
    }

    @Test
    void softDeleteItem_WhenItemExists_ShouldArchiveItem() {
        // Arrange
        Long id = 1L;

        when(itemRepository.findById(id))
                .thenReturn(Optional.of(item));

        when(itemRepository.save(item))
                .thenReturn(item);

        // Act
        ResponseEntity<?> response = service.SoftDeleteItem(id);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertInstanceOf(ApiMessage.class, response.getBody());

        ApiMessage body = (ApiMessage) response.getBody();
        assertEquals(200, body.status());
        assertEquals("Item successfully archived", body.message());

        assertEquals(Status.Archived, item.getStatus());

        verify(itemRepository).findById(id);
        verify(itemRepository).save(item);
    }

    @Test
    void softDeleteItem_WhenFindByIdThrowsException_ShouldReturnInternalServerError() {
        // Arrange
        Long id = 1L;

        when(itemRepository.findById(id))
                .thenThrow(new RuntimeException("Database error"));

        // Act
        ResponseEntity<?> response = service.SoftDeleteItem(id);

        // Assert
        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );

        ApiMessage body = (ApiMessage) response.getBody();
        assertEquals(500, body.status());
        assertEquals("Failed to connect to database", body.message());

        verify(itemRepository, never()).save(any(ItemDomain.class));
    }


    @Test
    void softDeleteItem_WhenSaveThrowsException_ShouldReturnInternalServerError() {
        // Arrange
        Long id = 1L;

        when(itemRepository.findById(id))
                .thenReturn(Optional.of(item));

        when(itemRepository.save(item))
                .thenThrow(new RuntimeException("Database error"));

        // Act
        ResponseEntity<?> response = service.SoftDeleteItem(id);

        // Assert
        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR,
                response.getStatusCode()
        );

        ApiMessage body = (ApiMessage) response.getBody();
        assertEquals(500, body.status());
        assertEquals("Failed to connect to database", body.message());

        assertEquals(Status.Archived, item.getStatus());

        verify(itemRepository).findById(id);
        verify(itemRepository).save(item);
    }
}
