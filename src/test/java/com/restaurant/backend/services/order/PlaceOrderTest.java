
package com.restaurant.backend.services.order;

import com.restaurant.backend.api.DTOs.OrderDTO;
import com.restaurant.backend.api.DTOs.requests.orders.CreateOrderItem;
import com.restaurant.backend.bll.domains.ItemDomain;
import com.restaurant.backend.bll.domains.OrderDomain;
import com.restaurant.backend.bll.domains.OrderItemDomain;
import com.restaurant.backend.bll.enums.Category;
import com.restaurant.backend.bll.enums.OrderItemStatus;
import com.restaurant.backend.bll.enums.Status;
import com.restaurant.backend.bll.services.OrderService;
import com.restaurant.backend.dal.interfaces.ItemRepository;
import com.restaurant.backend.dal.interfaces.OrderItemRepository;
import com.restaurant.backend.dal.interfaces.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InOrder;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlaceOrderTest {

    private static final Long SAVED_ORDER_ID = 42L;

    @Mock
    ItemRepository itemRepository;

    @Mock
    ObjectMapper objectMapper;

    @Mock
    OrderRepository orderRepository;

    @Mock
    OrderItemRepository orderItemRepository;

    @InjectMocks
    private OrderService service;

    private void orderRepositoryAssignsId() {
        when(orderRepository.save(any(OrderDomain.class)))
                .thenAnswer(invocation -> {
                    OrderDomain order = invocation.getArgument(0);

                    return new OrderDomain(
                            SAVED_ORDER_ID,
                            order.getTableId(),
                            order.getOrderNumber(),
                            order.getCreatedAt()
                    );
                });
    }

    private void itemRepositoryReturnsVisibleItem(Status status) {
        when(itemRepository.findById(any()))
                .thenAnswer(invocation -> Optional.of(
                        new ItemDomain(
                                invocation.getArgument(0),
                                "CheeseBurger",
                                2.50,
                                "Very accurate description.",
                                Category.Food,
                                "Burger",
                                status,
                                null
                        )
                ));
    }

    private void orderItemRepositoryReturnsInput() {
        when(orderItemRepository.save(any(OrderItemDomain.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void placeOrder_shouldReturnIdOfSavedOrder() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        itemRepositoryReturnsVisibleItem(Status.Visible);
        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        Long actual = service.createOrder(order, items);

        assertEquals(SAVED_ORDER_ID, actual);
    }

    @Test
    void placeOrder_shouldSaveOrderWithTableIdOrderNumberAndToday() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        ArgumentCaptor<OrderDomain> captor =
                ArgumentCaptor.forClass(OrderDomain.class);

        itemRepositoryReturnsVisibleItem(Status.Visible);
        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        verify(orderRepository).save(captor.capture());

        OrderDomain actual = captor.getValue();

        assertEquals(4L, actual.getTableId());
        assertEquals(1023L, actual.getOrderNumber());
        assertEquals(LocalDate.now(), actual.getCreatedAt());
    }

    @Test
    void placeOrder_shouldSaveEveryItemWithSavedOrderIdAndStatusOrdered() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items = List.of(
                new CreateOrderItem(12L),
                new CreateOrderItem(12L),
                new CreateOrderItem(7L)
        );

        ArgumentCaptor<OrderItemDomain> captor =
                ArgumentCaptor.forClass(OrderItemDomain.class);

        itemRepositoryReturnsVisibleItem(Status.Visible);
        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        verify(orderItemRepository, times(3)).save(captor.capture());

        List<OrderItemDomain> saved = captor.getAllValues();

        assertEquals(
                List.of(12L, 12L, 7L),
                saved.stream().map(OrderItemDomain::getItemId).toList()
        );

        for (OrderItemDomain item : saved) {
            assertEquals(SAVED_ORDER_ID, item.getOrderId());
            assertEquals(OrderItemStatus.Ordered, item.getStatus());
        }
    }

    @Test
    void placeOrder_shouldSaveOrderBeforeItems() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        itemRepositoryReturnsVisibleItem(Status.Visible);
        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        InOrder inOrder = inOrder(orderRepository, orderItemRepository);

        inOrder.verify(orderRepository).save(any(OrderDomain.class));
        inOrder.verify(orderItemRepository).save(any(OrderItemDomain.class));
    }

    @Test
    void placeOrder_shouldSaveTotalOfQuantityTimesUnitPrice() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items = List.of(
                new CreateOrderItem(12L, 2, null, null),
                new CreateOrderItem(7L)
        );

        ArgumentCaptor<OrderDomain> captor =
                ArgumentCaptor.forClass(OrderDomain.class);

        itemRepositoryReturnsVisibleItem(Status.Visible);
        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        verify(orderRepository).save(captor.capture());

        assertEquals(
                0,
                new BigDecimal("7.50").compareTo(captor.getValue().getTotal())
        );
    }

    @Test
    void placeOrder_shouldThrowAndSaveNothing_whenItemIsNotVisible() {

        OrderDTO order = new OrderDTO(
                4L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        itemRepositoryReturnsVisibleItem(Status.Archived);

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.createOrder(order, items)
        );

        assertEquals("Item is not available", ex.getMessage());

        verifyNoInteractions(orderRepository, orderItemRepository);
    }

    @Test
    void placeOrder_shouldThrowAndSaveNothing_whenTableIdIsNull() {

        OrderDTO order = new OrderDTO(
                null, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.createOrder(order, items)
        );

        assertEquals("Invalid Table ID", ex.getMessage());

        verifyNoInteractions(orderRepository, orderItemRepository);
    }

    @Test
    void placeOrder_shouldThrowAndSaveNothing_whenTableIdIsNegative() {

        OrderDTO order = new OrderDTO(
                -1L, 1023L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.createOrder(order, items)
        );

        assertEquals("Invalid Table ID", ex.getMessage());

        verifyNoInteractions(orderRepository, orderItemRepository);
    }


    @Test
    void placeOrder_shouldThrowAndSaveNothing_whenOrderNumberIsNegative() {

        OrderDTO order = new OrderDTO(
                4L, -5L, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.createOrder(order, items)
        );

        assertEquals("Invalid Order Number", ex.getMessage());

        verifyNoInteractions(orderRepository, orderItemRepository);
    }

    @Test
    void placeOrder_shouldAssignNextOrderNumberOfTheDay_whenOrderNumberIsNull() {

        OrderDTO order = new OrderDTO(
                4L, null, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        ArgumentCaptor<OrderDomain> captor =
                ArgumentCaptor.forClass(OrderDomain.class);

        itemRepositoryReturnsVisibleItem(Status.Visible);

        when(orderRepository.findLastOrderNumber(LocalDate.now()))
                .thenReturn(Optional.of(7L));

        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        verify(orderRepository).save(captor.capture());

        assertEquals(8L, captor.getValue().getOrderNumber());
    }

    @Test
    void placeOrder_shouldStartAtOne_whenNoOrderExistsToday() {

        OrderDTO order = new OrderDTO(
                4L, null, LocalDate.now(), OrderItemStatus.Ordered
        );

        List<CreateOrderItem> items =
                List.of(new CreateOrderItem(12L));

        ArgumentCaptor<OrderDomain> captor =
                ArgumentCaptor.forClass(OrderDomain.class);

        itemRepositoryReturnsVisibleItem(Status.Visible);

        when(orderRepository.findLastOrderNumber(LocalDate.now()))
                .thenReturn(Optional.empty());

        orderRepositoryAssignsId();
        orderItemRepositoryReturnsInput();

        service.createOrder(order, items);

        verify(orderRepository).save(captor.capture());

        assertEquals(1L, captor.getValue().getOrderNumber());
    }
}
