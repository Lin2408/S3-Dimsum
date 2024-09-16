package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.domain.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.RoleEnum;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import com.fontys.dimsumrestaurant.persistence.entity.UserRoleEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserConverterTest {

    @Test
    void convert() {
    }

    @Test
    void convertTest() {
        UserConverter userConverter = new UserConverter();

        // Create a sample UserEntity
        UserEntity userEntity = new UserEntity();
        userEntity.setName("JohnDoe");
        userEntity.setEmail("john.doe@example.com");
        userEntity.setPhonenumber(1234567890);
        userEntity.setAddressid(1L);

        // Call the convertTest method
        UserResponse userResponse = userConverter.convertTest(userEntity);

        // Assert that the converted UserResponse matches the expected values
        assertEquals("JohnDoe", userResponse.getUserName());
        assertEquals("john.doe@example.com", userResponse.getEmail());
        assertEquals(1234567890, userResponse.getPhoneNumber());
        assertEquals(1L, userResponse.getAddressID());
    }
}