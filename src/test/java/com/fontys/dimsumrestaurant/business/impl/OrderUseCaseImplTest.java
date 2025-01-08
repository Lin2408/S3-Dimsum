package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.OrderItemRequest;
import com.fontys.dimsumrestaurant.business.DTO.OrderRequest;
import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.domain.Category;
import com.fontys.dimsumrestaurant.domain.Item;
import com.fontys.dimsumrestaurant.domain.Status;
import com.fontys.dimsumrestaurant.persistence.OrderRepo;
import com.fontys.dimsumrestaurant.persistence.UserRepo;
import com.fontys.dimsumrestaurant.persistence.ItemRepo;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.entity.*;
import com.fontys.dimsumrestaurant.business.impl.OrderUseCaseImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.*;

class OrderUseCaseImplTest {

    @Mock
    private OrderRepo orderRepo;

    @Mock
    private UserRepo userRepo;

    @Mock
    private ItemRepo itemRepo;

    @Mock
    private CategoryRepo categoryRepo;

    @Mock
    private SimpMessagingTemplate simpMessagingTemplate;

    @InjectMocks
    private OrderUseCaseImpl orderUseCase;

    private UserEntity mockUser;
    private OrderEntity mockOrder;
    private ItemEntity mockItem;
    private CategoryEntity mockCategory;
    private OrderItemEntity mockOrderItem;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new UserEntity();
        mockUser.setId(1L);
        mockUser.setName("John Doe");

        mockCategory = new CategoryEntity();
        mockCategory.setId(1L);
        mockCategory.setCategoryName("Appetizers");

        mockItem = new ItemEntity();
        mockItem.setId(1L);
        mockItem.setItemName("Spring Roll");
        mockItem.setDescription("Delicious crispy spring rolls.");
        mockItem.setPrice(5.00);
        mockItem.setCategory(mockCategory);

        mockOrderItem = OrderItemEntity.builder()
                .id(1L)
                .item(mockItem)
                .quantity(2)
                .subtotalPrice(10.00)
                .build();

        // Setup mock order
        mockOrder = OrderEntity.builder()
                .id(1L)
                .user(mockUser)
                .totalPrice(20.00)
                .status(Status.PENDING)
                .orderDate(new Date())
                .orderItems(Collections.singletonList(mockOrderItem))
                .build();
    }



    @Test
    void testgetAllOrders_Success() {

        // Arrange:
        List<OrderEntity> mockOrders = Arrays.asList(mockOrder);
        when(orderRepo.findAll()).thenReturn(mockOrders);

        // Act
        List<OrderResponse> response = orderUseCase.getAllOrders();

        // Assert
        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals(mockOrder.getTotalPrice(), response.get(0).getTotalPrice());
        assertEquals(mockOrder.getStatus(), response.get(0).getStatus());
        assertEquals(mockOrder.getOrderDate(), response.get(0).getOrderDate());
        verify(orderRepo, times(1)).findAll();
    }


//    @Test
//    void testCreateOrder_Success() {
//        // Arrange
//        // Manually set the ID and description for the mock Category (domain object)
//        Category mockCategoryDomain = new Category();
//        mockCategoryDomain.setCategoryId(mockCategory.getId());
//        mockCategoryDomain.setCategoryName(mockCategory.getCategoryName());
//
//        // Manually set the ID and description for the mock Item (domain object)
//        Item mockItemDomain = new Item();
//        mockItemDomain.setItemId(mockItem.getId());
//        mockItemDomain.setItemName(mockItem.getItemName());
//        mockItemDomain.setPrice(mockItem.getPrice());
//        mockItemDomain.setCategory(mockCategoryDomain);  // Setting the category
//        mockItemDomain.setDescription("Delicious Spring Roll");  // Ensure description is set
//
//        // Create OrderItemRequest using the domain Item
//        OrderItemRequest mockOrderItemRequest = new OrderItemRequest(mockItemDomain, 2, 10.00);
//
//        // Create OrderRequest with the mock data
//        OrderRequest mockOrderRequest = new OrderRequest();
//        mockOrderRequest.setUserId(mockUser.getId());
//        mockOrderRequest.setTotalPrice(20.00);
//        mockOrderRequest.setStatus(Status.PENDING);
//        mockOrderRequest.setOrderDate(new Date());
//        mockOrderRequest.setItems(Arrays.asList(mockOrderItemRequest));
//
//        // Mock the repository behavior
//// Mock the repository behavior for saving OrderEntity
//        when(orderRepo.save(any(OrderEntity.class))).thenAnswer(invocation -> {
//            OrderEntity orderEntity = invocation.getArgument(0);
//            if (orderEntity.getId() == null) {
//                orderEntity.setId(1L);  // Manually set ID for persistence
//            }
//
//            // Manually set the IDs for OrderItemEntity
//            for (OrderItemEntity orderItem : orderEntity.getOrderItems()) {
//                if (orderItem.getId() == null) {
//                    orderItem.setId(1L);  // Simulate ID persistence for order items
//                }
//            }
//
//            return orderEntity;  // Return the modified order with the ID set
//        });
//
//
//        // Manually set ID for the OrderItemEntity to simulate it being persisted
//        mockOrderItem.setId(1L); // Ensure the ID is not null
//
//        // Act
//        OrderResponse orderResponse = orderUseCase.CreateOrder(mockOrderRequest);
//
//        // Assert
//        assertNotNull(orderResponse);
//        assertEquals(Status.PENDING, orderResponse.getStatus());
//        assertEquals(BigDecimal.valueOf(20.00), orderResponse.getTotalPrice());
//        verify(orderRepo, times(1)).save(any(OrderEntity.class));  // Verify interaction with orderRepo
//    }









    @Test
    void testGetOrdersById_Success() {
        // Arrange
        Long userId = 1L;
        List<OrderEntity> mockOrders = Collections.singletonList(mockOrder);

        when(orderRepo.findByuser_Id(userId)).thenReturn(mockOrders);

        // Act
        List<OrderResponse> orderResponses = orderUseCase.getOrdersByID(userId);

        // Assert
        assertNotNull(orderResponses);
        assertFalse(orderResponses.isEmpty());
        assertEquals(1, orderResponses.size());
        assertEquals(Status.PENDING, orderResponses.get(0).getStatus());

        assertEquals(20.0, orderResponses.get(0).getTotalPrice(), 0.001);

        verify(orderRepo, times(1)).findByuser_Id(userId);
    }

    @Test
    void testGetOrdersById_Failure_NoOrdersFound() {
        // Arrange
        Long userId = 1L;
        List<OrderEntity> mockOrders = Collections.emptyList();

        when(orderRepo.findByuser_Id(userId)).thenReturn(mockOrders);

        // Act
        List<OrderResponse> orderResponses = orderUseCase.getOrdersByID(userId);

        // Assert
        assertNotNull(orderResponses);
        assertTrue(orderResponses.isEmpty());

        // Verify that the repository method was called once
        verify(orderRepo, times(1)).findByuser_Id(userId);
    }




    @Test
    void testUpdateStatus_Success() {
        // Arrange
        Long orderId = 1L;
        Status newStatus = Status.DELIVERED;  // New status to set

        OrderEntity mockOrder = new OrderEntity();
        mockOrder.setId(orderId);
        mockOrder.setStatus(Status.PENDING);
        mockOrder.setTotalPrice(20.00);
        mockOrder.setUser(mockUser);
        mockOrder.setOrderDate(new Date());

        mockOrder.setOrderItems(new ArrayList<>());

        when(orderRepo.findById(orderId)).thenReturn(Optional.of(mockOrder));

        when(orderRepo.save(any(OrderEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        OrderResponse updatedOrderResponse = orderUseCase.UpdateStatus(orderId, newStatus);

        // Assert
        assertNotNull(updatedOrderResponse);
        assertEquals(newStatus, updatedOrderResponse.getStatus());
        assertEquals(orderId, updatedOrderResponse.getOrderID());
        assertEquals(20.00, updatedOrderResponse.getTotalPrice(), 0.01);
    }




    @Test
    void testGetTotalSalesInLastThreeMonths_Success() {
        // Arrange
        BigDecimal expectedTotalSales = BigDecimal.valueOf(100.00);

        // Mock
        when(orderRepo.getTotalSalesInDateRange(any(Date.class), any(Date.class)))
                .thenReturn(expectedTotalSales);

        // Act
        BigDecimal actualTotalSales = orderUseCase.getTotalSalesInLastThreeMonths();

        // Assert
        assertNotNull(actualTotalSales);
        assertEquals(expectedTotalSales, actualTotalSales);
    }

}