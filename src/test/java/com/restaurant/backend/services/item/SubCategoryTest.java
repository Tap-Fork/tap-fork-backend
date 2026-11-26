package com.restaurant.backend.services.item;


import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.ItemService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)

public class SubCategoryTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    @Test
    void getItemsBySubCategory_shouldReturnItems_whenItemsExist(){
        String subCategory = "pizza";

        ItemDomain item = new ItemDomain(
                1L,
                "Margherita",
                10.0,
                "Pizza with cheese",
                Category.Food,
                "pizza",
                Status.Visible);

        when(itemRepository.findDistinctBySubCategory(subCategory))
                .thenReturn(List.of(item));

        var result = itemService.getItemsBySubCategory(subCategory);

        assertEquals(1, result.size());
        assertEquals("Margherita", result.get(0).name());

        verify(itemRepository).findDistinctBySubCategory(subCategory);
    }

    @Test
    void getItemsBySubCategory_shouldReturnEmptyList_whenNoItemsExist() {

        String subCategory = "Pizza";

        when(itemRepository.findDistinctBySubCategory(subCategory))
                .thenReturn(List.of());

        var result = itemService.getItemsBySubCategory(subCategory);

        assertTrue(result.isEmpty());

        verify(itemRepository).findDistinctBySubCategory(subCategory);
    }

}
