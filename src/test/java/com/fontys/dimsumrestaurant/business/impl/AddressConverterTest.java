package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AddressConverterTest {

    @Test
    void convert() {
        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setPostcode("12345");
        addressEntity.setCity("SampleCity");
        addressEntity.setStreetname("SampleStreet");
        addressEntity.setStreetnumber(123);

        AddressResponse addressResponse = AddressConverter.convert(addressEntity);

        assertEquals(1L, addressResponse.getAddressID());
        assertEquals("12345", addressResponse.getPostCode());
        assertEquals("SampleCity", addressResponse.getCity());
        assertEquals("SampleStreet", addressResponse.getStreetName());
        assertEquals(123, addressResponse.getStreetNumber());
    }

    @Test
    void converttest() {
        AddressConverter addressConverter = new AddressConverter();

        AddressEntity addressEntity = new AddressEntity();
        addressEntity.setId(2L);
        addressEntity.setPostcode("67890");
        addressEntity.setCity("TestCity");
        addressEntity.setStreetname("TestStreet");
        addressEntity.setStreetnumber(456);

        AddressResponse addressResponse = addressConverter.converttest(addressEntity);

        assertEquals(2L, addressResponse.getAddressID());
        assertEquals("67890", addressResponse.getPostCode());
        assertEquals("TestCity", addressResponse.getCity());
        assertEquals("TestStreet", addressResponse.getStreetName());
        assertEquals(456, addressResponse.getStreetNumber());
    }
}