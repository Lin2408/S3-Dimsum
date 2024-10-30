package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;

public class ItemConverter {
    public static ItemResponse convert(ItemEntity item){

        CategoryResponse categoryResponse = CategoryResponse.builder()
                .categoryId(item.getCategory().getId())
                .categoryName(item.getCategory().getCategoryName())
                .build();

        return ItemResponse.builder()
                .itemId(item.getId())
                .itemName(item.getItemName())
                .description(item.getDescription())
                .price(item.getPrice())
                .categoryResponse(categoryResponse)
                .build();
    }
}
