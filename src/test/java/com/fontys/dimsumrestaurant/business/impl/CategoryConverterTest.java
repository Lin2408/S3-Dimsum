package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
class CategoryConverterTest {

    @Test
    void convert_validCategoryEntity_returnsCorrectCategoryResponse() {
        // Arrange
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setId(10L);
        categoryEntity.setCategoryName("Appetizers");

        // Ensure category is properly set for each item
        ItemEntity item1 = new ItemEntity();
        item1.setId(1L);
        item1.setItemName("Spring Rolls");
        item1.setDescription("Crispy rolls with vegetables");
        item1.setPrice(5.50);
        item1.setCategory(categoryEntity);

        ItemEntity item2 = new ItemEntity();
        item2.setId(2L);
        item2.setItemName("Dumplings");
        item2.setDescription("Steamed dumplings with pork filling");
        item2.setPrice(6.75);
        item2.setCategory(categoryEntity);

        // Add items to the category
        categoryEntity.setItems(List.of(item1, item2));

        // Act
        CategoryResponse categoryResponse = CategoryConverter.convert(categoryEntity);

        // Assert
        assertNotNull(categoryResponse);
        assertEquals(10L, categoryResponse.getCategoryId());
        assertEquals("Appetizers", categoryResponse.getCategoryName());

        List<ItemResponse> items = categoryResponse.getItems();
        assertNotNull(items);
        assertEquals(2, items.size());

        ItemResponse itemResponse1 = items.get(0);
        assertEquals(1L, itemResponse1.getItemId());
        assertEquals("Spring Rolls", itemResponse1.getItemName());
        assertEquals("Crispy rolls with vegetables", itemResponse1.getDescription());
        assertEquals(5.50, itemResponse1.getPrice());

        ItemResponse itemResponse2 = items.get(1);
        assertEquals(2L, itemResponse2.getItemId());
        assertEquals("Dumplings", itemResponse2.getItemName());
        assertEquals("Steamed dumplings with pork filling", itemResponse2.getDescription());
        assertEquals(6.75, itemResponse2.getPrice());
    }

}