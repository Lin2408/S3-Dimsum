package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class CategoryConverter {
    public static CategoryResponse convert(CategoryEntity categoryEntity) {
        return CategoryResponse.builder()
                .categoryId(categoryEntity.getId())
                .categoryName(categoryEntity.getCategoryName())
                .items(Optional.ofNullable(categoryEntity.getItems())
                        .orElse(List.of())
                        .stream()
                        .map(ItemConverter::convert)
                        .collect(Collectors.toList()))
                .build();
    }
}
