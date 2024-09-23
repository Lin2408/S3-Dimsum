package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.domain.AddressResponse;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import static org.junit.jupiter.api.Assertions.*;

class AddressConverterTest {

    @Test
    void convert() {
        // Create a sample AddressEntity
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setPostcode("12345");
        addressEntity.setCity("SampleCity");
        addressEntity.setStreetname("SampleStreet");
        addressEntity.setStreetnumber(123);

        // Call the convert method
        AddressResponse addressResponse = AddressConverter.convert(addressEntity);

        // Assert that the converted AddressResponse matches the expected values
        assertEquals(1L, addressResponse.getAddressID());
        assertEquals("12345", addressResponse.getPostCode());
        assertEquals("SampleCity", addressResponse.getCity());
        assertEquals("SampleStreet", addressResponse.getStreetName());
        assertEquals(123, addressResponse.getStreetNumber());
    }

    @Test
    void converttest() {
        // Create an instance of the AddressConverter
        AddressConverter addressConverter = new AddressConverter();

        // Create a sample AddressEntity
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(2L);
        addressEntity.setPostcode("67890");
        addressEntity.setCity("TestCity");
        addressEntity.setStreetname("TestStreet");
        addressEntity.setStreetnumber(456);

        // Call the converttest method
        AddressResponse addressResponse = addressConverter.converttest(addressEntity);

        // Assert that the converted AddressResponse matches the expected values
        assertEquals(2L, addressResponse.getAddressID());
        assertEquals("67890", addressResponse.getPostCode());
        assertEquals("TestCity", addressResponse.getCity());
        assertEquals("TestStreet", addressResponse.getStreetName());
        assertEquals(456, addressResponse.getStreetNumber());
    }
}