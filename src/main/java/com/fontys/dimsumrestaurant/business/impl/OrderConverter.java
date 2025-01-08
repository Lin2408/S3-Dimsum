package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.OrderItemResponse;
import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.OrderEntity;

import java.util.List;
import java.util.stream.Collectors;

public class OrderConverter {
    public static OrderResponse convert(OrderEntity order) {

        UserResponse userResponse = UserConverter.convert(order.getUser());

        List<OrderItemResponse> orderItems = order.getOrderItems().stream()
                .map(orderItem -> {
                    System.out.println("Converting OrderItemEntity: " + orderItem);
                    return OrderItemConverter.convertToResponse(orderItem);
                })
                .collect(Collectors.toList());

        return OrderResponse.builder()
                .orderID(order.getId())
                .userResponse(userResponse)
                .items(orderItems)
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .orderDate(order.getOrderDate())
                .build();
    }
}
