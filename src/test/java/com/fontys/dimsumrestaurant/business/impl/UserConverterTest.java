package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserConverterTest {

    @Test
    void convert() {
        UserConverter userConverter = new UserConverter();

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setPostcode("1234AB");
        addressEntity.setCity("Amsterdam");
        addressEntity.setStreetname("Main Street");
        addressEntity.setStreetnumber(10);

        UserEntity userEntity = new UserEntity();
        userEntity.setName("JohnDoe");
        userEntity.setEmail("john.doe@example.com");
        userEntity.setPhonenumber(1234567890);
        userEntity.setAddressEntity(addressEntity);

        UserResponse userResponse = userConverter.convert(userEntity);

        assertEquals("JohnDoe", userResponse.getUserName());
        assertEquals("john.doe@example.com", userResponse.getEmail());
        assertEquals(1234567890, userResponse.getPhoneNumber());

        AddressResponse addressResponse = userResponse.getAddress();
        assertNotNull(addressResponse);
        assertEquals(1L, addressResponse.getAddressID());
        assertEquals("1234AB", addressResponse.getPostCode());
        assertEquals("Amsterdam", addressResponse.getCity());
        assertEquals("Main Street", addressResponse.getStreetName());
        assertEquals(10, addressResponse.getStreetNumber());
    }
}