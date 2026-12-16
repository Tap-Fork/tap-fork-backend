package com.restaurant.backend.services.revenue.target;

import com.restaurant.backend.bll.domains.RestaurantDomain;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.RevenueService;
import com.restaurant.backend.dal.interfaces.RestaurantRepository;
import com.restaurant.backend.dal.models.Restaurant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GetTargetRevenueTest {
    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RevenueService service;

    private Long restaurantId = 1L;

    @Test
    void getTargetRevenue_shouldReturnTargetRevenue_whenRestaurantIdIsCorrect() {
        // Arrange
        BigDecimal expected = BigDecimal.valueOf(13000);
        RestaurantDomain restaurant = new RestaurantDomain(restaurantId, expected);

        when(restaurantRepository.findById(anyLong()))
                .thenReturn(restaurant);

        // Act
        BigDecimal actual = service.getTargetRevenue(restaurant.getId());

        // Assert
        assertEquals(expected, actual);
    }

    @Test
    void getTargetRevenue_shouldThrowNullPointerError_whenRestaurantIdIsIncorrect() {
        // Arrange
        BigDecimal expected = BigDecimal.valueOf(13000);
        RestaurantDomain restaurant = new RestaurantDomain(restaurantId, expected);

        when(restaurantRepository.findById(anyLong()))
                .thenReturn(null);

        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> service.getTargetRevenue(restaurant.getId())
        );
    }
}
