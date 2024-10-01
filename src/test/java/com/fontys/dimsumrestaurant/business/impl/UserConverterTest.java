package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserConverterTest {

    @Test
    void convert() {
    }

    @Test
    void convertTest() {
        UserConverter userConverter = new UserConverter();

        UserEntity userEntity = new UserEntity();
        userEntity.setName("JohnDoe");
        userEntity.setEmail("john.doe@example.com");
        userEntity.setPhonenumber(1234567890);
        userEntity.setAddressid(1L);

        UserResponse userResponse = userConverter.convertTest(userEntity);

        // Assert
        assertEquals("JohnDoe", userResponse.getUserName());
        assertEquals("john.doe@example.com", userResponse.getEmail());
        assertEquals(1234567890, userResponse.getPhoneNumber());
        assertEquals(1L, userResponse.getAddressID());
    }
}