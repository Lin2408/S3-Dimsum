package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.OrderItemResponse;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.OrderItemEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;

public class OrderItemConverter {

    public static OrderItemResponse convertToResponse(OrderItemEntity orderItemEntity) {
        ItemResponse itemResponse = ItemConverter.convert(orderItemEntity.getItem());

        return OrderItemResponse.builder()
                .orderitemID(orderItemEntity.getId())
                .itemResponse(itemResponse)
                .quantity(orderItemEntity.getQuantity())
                .subtotalprice(orderItemEntity.getSubtotalPrice())
                .build();
    }
}