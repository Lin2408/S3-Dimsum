package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;

public class ItemConverter {
    public static ItemResponse convert(ItemEntity item){
        return ItemResponse.builder()
                .itemId(item.getId())
                .itemName(item.getItemName())
                .description(item.getDescription())
                .price(item.getPrice())
                .categoryId(item.getCategory().getId())
                .build();
    }
}
