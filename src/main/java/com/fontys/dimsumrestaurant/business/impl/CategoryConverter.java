package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import java.util.stream.Collectors;

public class CategoryConverter {
    public static CategoryResponse convert(CategoryEntity categoryEntity) {
        return CategoryResponse.builder()
                .categoryId(categoryEntity.getId())
                .categoryName(categoryEntity.getCategoryName())
                .items(categoryEntity.getItems().stream()
                        .map(ItemConverter::convert)
                        .collect(Collectors.toList()))
                .build();
    }
}
