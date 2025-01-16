package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.OrderUseCase;
import com.fontys.dimsumrestaurant.business.DTO.OrderRequest;
import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.domain.Status;
import com.fontys.dimsumrestaurant.persistence.ItemRepo;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.OrderRepo;
import com.fontys.dimsumrestaurant.persistence.UserRepo;
import com.fontys.dimsumrestaurant.persistence.entity.*;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.messaging.simp.SimpMessagingTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.stream.Collectors;

import java.util.List;

@Service
@AllArgsConstructor
public class OrderUseCaseImpl implements OrderUseCase {

    private final OrderRepo orderRepo;
    private final UserRepo userRepo;
    private final ItemRepo itemRepo;
    private final CategoryRepo categoryRepo;

    @Autowired
    private final SimpMessagingTemplate simpMessagingTemplate;


    @Override
    public List<OrderResponse> getAllOrders() {
        List<OrderEntity> orderEntities = orderRepo.findAll();
        return orderEntities.stream()
                .map(OrderConverter::convert)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse CreateOrder(OrderRequest request) {

        try {
            UserEntity userEntity = userRepo.findById(request.getUserId())
                    .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + request.getUserId()));

            List<OrderItemEntity> orderItemEntities = request.getItems().stream()
                    .map(orderItemRequest -> {
                        ItemEntity itemEntity = itemRepo.findById(orderItemRequest.getItem().getItemId())
                                .orElseThrow(() -> new IllegalArgumentException("Item not found with id: "
                                        + orderItemRequest.getItem().getItemId()));

                        CategoryEntity categoryEntity = categoryRepo.findById(orderItemRequest.getItem().getCategory().getCategoryId())
                                .orElseThrow(() -> new IllegalArgumentException("Category not found with id: "
                                        + orderItemRequest.getItem().getCategory().getCategoryId()));

                        itemEntity.setCategory(categoryEntity);

                        return OrderItemEntity.builder()
                                .item(itemEntity)
                                .quantity(orderItemRequest.getQuantity())
                                .subtotalPrice(orderItemRequest.getSubtotalPrice())
                                .build();
                    })
                    .collect(Collectors.toList());

            OrderEntity entity = OrderEntity.builder()
                    .user(userEntity)
                    .orderItems(orderItemEntities)
                    .totalPrice(request.getTotalPrice())
                    .status(request.getStatus())
                    .orderDate(request.getOrderDate())
                    .build();

            orderRepo.save(entity);

            String notificationMessage = "New order created by user ID: " + request.getUserId();
            System.out.println("Sending notification message: " + notificationMessage);  // Print message for debugging
            simpMessagingTemplate.convertAndSend("/user/4/queue/notifications", notificationMessage);



            return OrderConverter.convert(entity);

        } catch (Exception e) {
            throw new RuntimeException("Failed to create order. Please try again.", e);
        }
    }

    @Override
    public List<OrderResponse> getOrdersByID(long userId) {
        List<OrderEntity> orderEntities = orderRepo.findByuser_Id(userId);

        if (orderEntities == null || orderEntities.isEmpty()) {
            return Collections.emptyList();
        }

        return orderEntities.stream()
                .map(OrderConverter::convert)
                .collect(Collectors.toList());
    }


    @Override
    public OrderResponse UpdateStatus(long orderId, Status status) {
        System.out.println("Updating status for order with ID: " + orderId);

        OrderEntity existingOrder = orderRepo.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found with id: " + orderId));

        existingOrder.setStatus(status);

        orderRepo.save(existingOrder);

        return OrderConverter.convert(existingOrder);
    }

    @Override
    public BigDecimal getTotalSalesInLastThreeMonths() {
        Date lastThreeMonthsStartDate = Date.from(LocalDate.now().minusMonths(2).atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date lastThreeMonthsEndDate = Date.from(LocalDate.now().atStartOfDay(ZoneId.systemDefault()).toInstant());

        return orderRepo.getTotalSalesInDateRange(lastThreeMonthsStartDate, lastThreeMonthsEndDate);
    }

    @Override
    public BigDecimal getTotalSalesByUserId(long userId) {
        return orderRepo.getTotalSalesByUserId(userId);
    }

    @Override
    public BigDecimal getAverageOrderValue() {
        return orderRepo.getAverageOrderValue();
    }

    @Override
    public List<Object[]> getTotalOrderAmountPerUserByCategory(long categoryId) {
        return orderRepo.getTotalOrderAmountPerUserByCategory(categoryId);
    }

}
