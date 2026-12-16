package com.restaurant.backend.services.revenue.target;

import com.restaurant.backend.bll.domains.RestaurantDomain;
import com.restaurant.backend.bll.services.RevenueService;
import com.restaurant.backend.dal.interfaces.RestaurantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UpdateTargetRevenueTest {
    @Mock
    private RestaurantRepository restaurantRepository;

    @InjectMocks
    private RevenueService service;

    private Long restaurantId = 1L;

    @Test
    void updateTargetRevenue_shouldSetTargetRevenue_whenRestaurantIdIsCorrect() {
        // Arrange
        BigDecimal targetRevenue = BigDecimal.valueOf(13000);
        RestaurantDomain restaurant = new RestaurantDomain(restaurantId, targetRevenue);

        when(restaurantRepository.findById(anyLong()))
                .thenReturn(restaurant);

        // Act
        service.updateTargetRevenue(restaurant.getId(), restaurant.getTargetRevenue());

        // Assert
        verify(restaurantRepository).save(restaurant);
    }

    @Test
    void updateTargetRevenue_shouldThrowNullPointerError_whenRestaurantIdIsIncorrect() {
        // Arrange
        BigDecimal targetRevenue = BigDecimal.valueOf(13000);
        RestaurantDomain restaurant = new RestaurantDomain(restaurantId, targetRevenue);

        when(restaurantRepository.findById(anyLong()))
                .thenReturn(null);

        // Act & Assert
        assertThrows(
                NullPointerException.class,
                () -> service.updateTargetRevenue(restaurant.getId(), restaurant.getTargetRevenue())
        );
    }
}
