package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.OrderItemResponse;
import com.fontys.dimsumrestaurant.business.DTO.OrderResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.OrderEntity;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import com.fontys.dimsumrestaurant.persistence.entity.OrderItemEntity;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.domain.Status;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderConverterTest {

    @Test
    void testConvert() {
        // Create and initialize AddressEntity
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setPostcode("1234AB");
        addressEntity.setCity("Eindhoven");
        addressEntity.setStreetname("Main Street");
        addressEntity.setStreetnumber(42);

        // Create and initialize UserEntity
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setName("JohnDoe");
        userEntity.setEmail("john.doe@example.com");
        userEntity.setPhonenumber(1234567890);
        userEntity.setAddressEntity(addressEntity);

        // Create and initialize CategoryEntity
        CategoryEntity categoryEntity = new CategoryEntity();
        categoryEntity.setId(1L);
        categoryEntity.setCategoryName("Dim Sum");

        // Create and initialize ItemEntities
        ItemEntity item1 = new ItemEntity();
        item1.setId(1L);
        item1.setItemName("Spring Roll");
        item1.setPrice(10.0);
        item1.setCategory(categoryEntity);

        ItemEntity item2 = new ItemEntity();
        item2.setId(2L);
        item2.setItemName("Dumpling");
        item2.setPrice(15.0);
        item2.setCategory(categoryEntity);

        // Create and initialize OrderItemEntities
        OrderItemEntity orderItem1 = new OrderItemEntity();
        orderItem1.setId(1L); // Set the id for orderItem1
        orderItem1.setQuantity(2);
        orderItem1.setSubtotalPrice(20.0);
        orderItem1.setItem(item1); // Associate with item1

        OrderItemEntity orderItem2 = new OrderItemEntity();
        orderItem2.setId(2L); // Set the id for orderItem2
        orderItem2.setQuantity(3);
        orderItem2.setSubtotalPrice(45.0);
        orderItem2.setItem(item2); // Associate with item2

        List<OrderItemEntity> orderItems = Arrays.asList(orderItem1, orderItem2);

        // Create and initialize OrderEntity
        OrderEntity orderEntity = new OrderEntity();
        orderEntity.setId(1L);
        orderEntity.setUser(userEntity);
        orderEntity.setOrderItems(orderItems);
        orderEntity.setTotalPrice(65.0);
        orderEntity.setStatus(Status.DELIVERED);
        orderEntity.setOrderDate(new Date()); // Use java.util.Date

        // Call the convert method from OrderConverter
        OrderResponse response = OrderConverter.convert(orderEntity);

        // Assertions
        assertNotNull(response);
        assertEquals(1L, response.getOrderID());
        assertEquals(65.0, response.getTotalPrice());
        assertEquals(Status.DELIVERED, response.getStatus());
        assertEquals(orderEntity.getOrderDate(), response.getOrderDate());

        // Assert UserResponse
        assertNotNull(response.getUserResponse());
        assertEquals("JohnDoe", response.getUserResponse().getUserName());

        // Assert OrderItems
        assertNotNull(response.getItems());
        assertEquals(2, response.getItems().size());

        // Assert that each item in the response has expected values
        OrderItemResponse itemResponse1 = response.getItems().get(0);
        assertNotNull(itemResponse1);
        assertEquals(1L, itemResponse1.getOrderitemID());
        assertEquals(2, itemResponse1.getQuantity());
        assertEquals(20.0, itemResponse1.getSubtotalprice());

        OrderItemResponse itemResponse2 = response.getItems().get(1);
        assertNotNull(itemResponse2);
        assertEquals(2L, itemResponse2.getOrderitemID());
        assertEquals(3, itemResponse2.getQuantity());
        assertEquals(45.0, itemResponse2.getSubtotalprice());
    }
}