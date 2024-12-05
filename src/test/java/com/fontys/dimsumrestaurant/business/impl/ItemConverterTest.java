package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemConverterTest {

    @Test
    void convert() {
        // Arrange
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setId(1L);
        categoryEntity.setCategoryName("Main Dishes");

        ItemEntity itemEntity = new ItemEntity();
        itemEntity.setId(10L);
        itemEntity.setItemName("Sweet and Sour Chicken");
        itemEntity.setDescription("Crispy chicken in sweet and sour sauce");
        itemEntity.setPrice(12.99);
        itemEntity.setCategory(categoryEntity);

        // Act
        ItemResponse itemResponse = ItemConverter.convert(itemEntity);

        // Assert
        assertNotNull(itemResponse);
        assertEquals(10L, itemResponse.getItemId());
        assertEquals("Sweet and Sour Chicken", itemResponse.getItemName());
        assertEquals("Crispy chicken in sweet and sour sauce", itemResponse.getDescription());
        assertEquals(12.99, itemResponse.getPrice());

        CategoryResponse categoryResponse = itemResponse.getCategoryResponse();
        assertNotNull(categoryResponse);
        assertEquals(1L, categoryResponse.getCategoryId());
        assertEquals("Main Dishes", categoryResponse.getCategoryName());
    }
}