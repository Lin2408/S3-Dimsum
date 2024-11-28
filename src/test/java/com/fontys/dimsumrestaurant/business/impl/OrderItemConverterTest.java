package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.OrderItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.OrderItemEntity;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

class OrderItemConverterTest {

    @Test
    void testConvertToResponse() {
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setId(1L);
        categoryEntity.setCategoryName("Dim Sum");

        ItemEntity itemEntity = new ItemEntity();
        itemEntity.setId(2L);
        itemEntity.setItemName("Shrimp Dumpling");
        itemEntity.setPrice(5.0);
        itemEntity.setCategory(categoryEntity);

        OrderItemEntity orderItemEntity = new OrderItemEntity();
        orderItemEntity.setId(3L);
        orderItemEntity.setItem(itemEntity);
        orderItemEntity.setQuantity(4);
        orderItemEntity.setSubtotalPrice(20.0);

        OrderItemResponse response = OrderItemConverter.convertToResponse(orderItemEntity);

        assertNotNull(response);
        assertEquals(3L, response.getOrderitemID());
        assertEquals(4, response.getQuantity());
        assertEquals(20.0, response.getSubtotalprice());

        ItemResponse itemResponse = response.getItemResponse();
        assertNotNull(itemResponse);
        assertEquals(2L, itemResponse.getItemId());
        assertEquals("Shrimp Dumpling", itemResponse.getItemName());
        assertEquals(5.0, itemResponse.getPrice());
        assertNotNull(itemResponse.getCategoryResponse());
    }

}