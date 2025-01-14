package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.UnauthorizedAccessException;
import com.fontys.dimsumrestaurant.persistence.AddressRepo;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class AddressUseCaseImplTest {

    @Mock
    private AddressRepo addressRepo;

    @InjectMocks
    private AddressUseCaseImpl addressUseCase;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testCreateAddress_Success() {
        // Arrange
        AddressRequest request = new AddressRequest("12345", "Sample City", "Sample Street", 1);
        AddressEntity savedEntity = AddressEntity.builder()
                .id(1L)
                .postcode("12345")
                .city("Sample City")
                .streetname("Sample Street")
                .streetnumber(1)
                .build();

        when(addressRepo.save(any(AddressEntity.class))).thenReturn(savedEntity);

        // Act
        AddressResponse response = addressUseCase.CreateAddress(request);

        // Assert
        assertEquals("12345", response.getPostCode());
        assertEquals("Sample City", response.getCity());
        assertEquals(1, response.getStreetNumber());
        verify(addressRepo).save(any(AddressEntity.class));
    }

    @Test
    public void testDeleteAddress_Success() {
        // Arrange
        long addressId = 1L;

        // Act
        addressUseCase.DeleteAddress(addressId);

        // Assert
        verify(addressRepo).deleteById(addressId);
    }

    @Test
    public void testGetAddressById_Success() {
        // Arrange
        long addressId = 1L;
        AddressEntity addressEntity = AddressEntity.builder()
                .id(addressId)
                .postcode("12345")
                .city("Sample City")
                .streetname("Sample Street")
                .streetnumber(1)
                .build();

        when(addressRepo.findById(addressId)).thenReturn(Optional.of(addressEntity));

        // Act
        AddressResponse response = addressUseCase.GetAddressByID(addressId);

        // Assert
        assertEquals("12345", response.getPostCode());
        assertEquals("Sample City", response.getCity());
        assertEquals("Sample Street", response.getStreetName());
        assertEquals(1, response.getStreetNumber());
        verify(addressRepo).findById(addressId);
    }


    @Test
    public void testUpdateAddress_Success() {

        // Arrange
        long addressId = 1L;
        long userId = 1001L;
        AddressRequest request = new AddressRequest("12345", "Updated City", "Updated Street", 2);

        AddressEntity existingAddress = AddressEntity.builder()
                .id(addressId)
                .postcode("12345")
                .city("Old City")
                .streetname("Old Street")
                .streetnumber(1)
                .userEntity(UserEntity.builder()
                        .id(userId)
                        .build())
                .build();

        when(addressRepo.findById(addressId)).thenReturn(Optional.of(existingAddress));
        when(addressRepo.save(any(AddressEntity.class))).thenReturn(existingAddress);

        // Act
        AddressResponse response = addressUseCase.UpdateAddress(addressId, userId, request);

        // Assert
        assertEquals("12345", response.getPostCode());
        assertEquals("Updated City", response.getCity());
        assertEquals("Updated Street", response.getStreetName());
        assertEquals(2, response.getStreetNumber());
        verify(addressRepo).findById(addressId);
        verify(addressRepo).save(existingAddress);
    }


    @Test
    public void testUpdateAddress_ShouldThrowUnauthorizedAccessException() {
        // Arrange
        long addressId = 1L;
        long userId = 1001L;
        AddressRequest request = new AddressRequest("12345", "Updated City", "Updated Street", 2);

        AddressEntity existingAddress = AddressEntity.builder()
                .id(addressId)
                .postcode("12345")
                .city("Old City")
                .streetname("Old Street")
                .streetnumber(1)
                .userEntity(UserEntity.builder()
                        .id(9999L)
                        .build())
                .build();

        when(addressRepo.findById(addressId)).thenReturn(Optional.of(existingAddress));

        // Act & Assert
        UnauthorizedAccessException exception = assertThrows(UnauthorizedAccessException.class, () ->
                addressUseCase.UpdateAddress(addressId, userId, request)
        );
        assertEquals("You are not authorized to update this address.", exception.getMessage());
    }

    @Test
    public void testUpdateAddress_ShouldThrowAddressNotFoundException() {
        // Arrange
        long addressId = 1L;
        long userId = 1001L;
        AddressRequest request = new AddressRequest("12345", "Updated City", "Updated Street", 2);

        when(addressRepo.findById(addressId)).thenReturn(Optional.empty());

        // Act & Assert
        AddressNotFoundException exception = assertThrows(AddressNotFoundException.class, () ->
                addressUseCase.UpdateAddress(addressId, userId, request)
        );
        assertEquals("404 NOT_FOUND \"Address not found with ID: 1\"", exception.getMessage());
    }



}