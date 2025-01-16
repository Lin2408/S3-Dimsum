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
        when(userRepo.findById(1L)).thenReturn(Optional.of(mockUser));


        mockCategory = new CategoryEntity();
        mockCategory.setId(1L);
        mockCategory.setCategoryName("Appetizers");
        when(categoryRepo.findById(1L)).thenReturn(Optional.of(mockCategory));


        mockItem = new ItemEntity();
        mockItem.setId(1L);
        mockItem.setItemName("Spring Roll");
        mockItem.setDescription("Delicious crispy spring rolls.");
        mockItem.setPrice(5.00);
        mockItem.setCategory(mockCategory);
        when(itemRepo.findById(1L)).thenReturn(Optional.of(mockItem));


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


    @Test
    void testCreateOrder_Success() {
        // Arrange
        Category mockCategoryDomain = new Category();
        mockCategoryDomain.setCategoryId(mockCategory.getId());
        mockCategoryDomain.setCategoryName(mockCategory.getCategoryName());

        Item mockItemDomain = new Item();
        mockItemDomain.setItemId(mockItem.getId());
        mockItemDomain.setItemName(mockItem.getItemName());
        mockItemDomain.setPrice(mockItem.getPrice());
        mockItemDomain.setCategory(mockCategoryDomain);
        mockItemDomain.setDescription("Delicious Spring Roll");

        OrderItemRequest mockOrderItemRequest = new OrderItemRequest(mockItemDomain, 2, 10.00);

        OrderRequest mockOrderRequest = new OrderRequest();
        mockOrderRequest.setUserId(mockUser.getId());
        mockOrderRequest.setTotalPrice(20.00);
        mockOrderRequest.setStatus(Status.PENDING);
        mockOrderRequest.setOrderDate(new Date());
        mockOrderRequest.setItems(Arrays.asList(mockOrderItemRequest));

        when(orderRepo.save(any(OrderEntity.class))).thenAnswer(invocation -> {
            OrderEntity orderEntity = invocation.getArgument(0);
            if (orderEntity.getId() == null) {
                orderEntity.setId(1L);
            }

            for (OrderItemEntity orderItem : orderEntity.getOrderItems()) {
                if (orderItem.getId() == null) {
                    orderItem.setId(1L);
                }
            }

            return orderEntity;
        });

        // Act
        OrderResponse orderResponse = orderUseCase.CreateOrder(mockOrderRequest);

        // Assert
        assertNotNull(orderResponse);
        assertEquals(Status.PENDING, orderResponse.getStatus());
        assertEquals(20.00, orderResponse.getTotalPrice());
        verify(orderRepo, times(1)).save(any(OrderEntity.class));
    }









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


    @Test
    void testGetTotalSalesByUserId_Success() {
        // Arrange
        long userId = 1L;
        BigDecimal expectedTotalSales = BigDecimal.valueOf(100.00);

        // Mock the behavior of orderRepo
        when(orderRepo.getTotalSalesByUserId(userId)).thenReturn(expectedTotalSales);

        // Act
        BigDecimal actualTotalSales = orderUseCase.getTotalSalesByUserId(userId);

        // Assert
        assertNotNull(actualTotalSales);
        assertEquals(expectedTotalSales, actualTotalSales);

        // Verify the method in orderRepo is called once with the correct userId
        verify(orderRepo, times(1)).getTotalSalesByUserId(userId);
    }

    @Test
    void testGetTotalSalesByUserId_Failure() {
        // Arrange
        long userId = 1L;
        when(orderRepo.getTotalSalesByUserId(userId)).thenReturn(BigDecimal.ZERO);

        // Act
        BigDecimal actualTotalSales = orderUseCase.getTotalSalesByUserId(userId);

        // Assert
        assertNotNull(actualTotalSales);
        assertEquals(BigDecimal.ZERO, actualTotalSales);

        // Verify the method in orderRepo is called once with the correct userId
        verify(orderRepo, times(1)).getTotalSalesByUserId(userId);
    }

    @Test
    void testGetAverageOrderValue_Success() {
        // Arrange
        BigDecimal expectedAverageOrderValue = BigDecimal.valueOf(25.00);

        // Mock the behavior of orderRepo
        when(orderRepo.getAverageOrderValue()).thenReturn(expectedAverageOrderValue);

        // Act
        BigDecimal actualAverageOrderValue = orderUseCase.getAverageOrderValue();

        // Assert
        assertNotNull(actualAverageOrderValue);
        assertEquals(expectedAverageOrderValue, actualAverageOrderValue);

        // Verify the method in orderRepo is called once
        verify(orderRepo, times(1)).getAverageOrderValue();
    }

    @Test
    void testGetAverageOrderValue_Failure() {
        // Arrange
        when(orderRepo.getAverageOrderValue()).thenReturn(BigDecimal.ZERO);

        // Act
        BigDecimal actualAverageOrderValue = orderUseCase.getAverageOrderValue();

        // Assert
        assertNotNull(actualAverageOrderValue);
        assertEquals(BigDecimal.ZERO, actualAverageOrderValue);

        // Verify the method in orderRepo is called once
        verify(orderRepo, times(1)).getAverageOrderValue();
    }

    @Test
    void testGetTotalOrderAmountPerUserByCategory_Success() {
        // Arrange
        long categoryId = 1L;

        List<Object[]> mockResult = new ArrayList<>();
        Object[] mockRow = new Object[]{mockUser, BigDecimal.valueOf(50.00)};
        mockResult.add(mockRow);

        when(orderRepo.getTotalOrderAmountPerUserByCategory(categoryId)).thenReturn(mockResult);

        // Act
        List<Object[]> result = orderUseCase.getTotalOrderAmountPerUserByCategory(categoryId);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(mockUser, result.get(0)[0]);
        assertEquals(BigDecimal.valueOf(50.00), result.get(0)[1]);

        verify(orderRepo, times(1)).getTotalOrderAmountPerUserByCategory(categoryId);
    }
}