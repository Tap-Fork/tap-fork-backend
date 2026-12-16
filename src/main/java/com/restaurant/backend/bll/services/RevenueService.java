package com.restaurant.backend.bll.services;

import com.restaurant.backend.bll.domains.RestaurantDomain;
import com.restaurant.backend.bll.enums.RevenuePeriod;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import com.restaurant.backend.dal.interfaces.RestaurantRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;

@Service
public class RevenueService {

    public final OrderRepository orderRepository;
    public final RestaurantRepository restaurantRepository;

    public RevenueService(OrderRepository orderRepository, RestaurantRepository restaurantRepository) {
        this.orderRepository = orderRepository;
        this.restaurantRepository = restaurantRepository;
    }

    public BigDecimal calculateRevenue(RevenuePeriod period) {

        ZoneId zone = ZoneId.of("Europe/Amsterdam");
        LocalDate today = LocalDate.now(zone);

        LocalDate startDate;
        LocalDate endDate;

        switch (period) {
            case Daily -> {
                startDate = today;
                endDate = today.plusDays(1);
            }

            case Weekly -> {
                startDate = today.with(
                        TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)
                );
                endDate = startDate.plusWeeks(1);
            }

            case Monthly -> {
                startDate = today.withDayOfMonth(1);
                endDate = startDate.plusMonths(1);
            }

            default -> throw new IllegalArgumentException(
                    "Invalid revenue period"
            );
        }

            LocalDate start = LocalDate.from(
                startDate.atStartOfDay(zone).toInstant()
        );

        LocalDate end = LocalDate.from(
                endDate.atStartOfDay(zone).toInstant()
        );

        BigDecimal revenue =
                orderRepository.calculateRevenueBetweenDates(start, end);

        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    public BigDecimal getTargetRevenue(Long restaurantId) {
        RestaurantDomain domain = restaurantRepository.findById(restaurantId);
        return domain.getTargetRevenue();
    }

    public void updateTargetRevenue(Long restaurantId, BigDecimal targetRevenue) {
        RestaurantDomain domain = restaurantRepository.findById(restaurantId);
        domain.setTargetRevenue(targetRevenue);
        restaurantRepository.save(domain);
    }
}
