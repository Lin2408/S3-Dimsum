package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserRequest;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.BadRequestException;
import com.fontys.dimsumrestaurant.business.exception.UserNotFoundException;
import com.fontys.dimsumrestaurant.persistence.UserRepo;
import com.fontys.dimsumrestaurant.persistence.AddressRepo;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import com.fontys.dimsumrestaurant.persistence.entity.UserRoleEntity;
import com.fontys.dimsumrestaurant.persistence.entity.RoleEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserUseCaseImplTest {

    @Mock
    private UserRepo userRepo;

    @Mock
    private AddressRepo addressRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserUseCaseImpl userUseCase;

    private UserRequest userRequest;
    private UserEntity userEntity;
    private AddressEntity addressEntity;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        addressEntity = new AddressEntity();
        addressEntity.setId(1L);
        addressEntity.setStreetname("Sample Street");
        addressEntity.setCity("Sample City");
        addressEntity.setPostcode("12345");
        addressEntity.setStreetnumber(123);

        userRequest = new UserRequest();
        userRequest.setEmail("testuser@example.com");
        userRequest.setPassword("password123");
        userRequest.setUserName("Test User");
        userRequest.setPhoneNumber(123456789);
        userRequest.setAddressID(1L);

        userEntity = UserEntity.builder()
                .id(1L)
                .email("testuser@example.com")
                .password("encodedPassword")
                .name("Test User")
                .phonenumber(123456789)
                .addressEntity(addressEntity)
                .build();
    }

    @Test
    void testGetAllUser() {
        // Arrange
        when(userRepo.findAll()).thenReturn(List.of(userEntity));

        // Act
        List<UserResponse> result = userUseCase.getAllUser();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Test User", result.get(0).getUserName());
        verify(userRepo, times(1)).findAll();
    }

    @Test
    void testCreateUser() {
        // Arrange
        when(passwordEncoder.encode(userRequest.getPassword())).thenReturn("encodedPassword");
        when(addressRepo.findById(userRequest.getAddressID())).thenReturn(Optional.of(addressEntity));
        when(userRepo.save(any(UserEntity.class))).thenReturn(userEntity);

        // Act
        UserResponse result = userUseCase.CreateUser(userRequest);

        // Assert
        assertNotNull(result);
        assertEquals("Test User", result.getUserName());
        assertEquals("testuser@example.com", result.getEmail());
        assertEquals(123456789, result.getPhoneNumber());
        assertNotNull(result.getAddress());
        assertEquals("Sample Street", result.getAddress().getStreetName());
        assertEquals("Sample City", result.getAddress().getCity());
        assertEquals("12345", result.getAddress().getPostCode());
        verify(userRepo, times(1)).save(any(UserEntity.class));
    }

    @Test
    void testDeleteUser() {
        // Act
        userUseCase.DeleteUser(1L);

        // Assert
        verify(userRepo, times(1)).deleteById(1L);
    }

    @Test
    void testGetUserByID_UserFound() {
        // Arrange
        when(userRepo.findById(1L)).thenReturn(Optional.of(userEntity));

        // Act
        UserResponse result = userUseCase.GetUserByID(1L);

        // Assert
        assertNotNull(result);
        assertEquals("Test User", result.getUserName());
        assertEquals("testuser@example.com", result.getEmail());
        assertEquals(123456789, result.getPhoneNumber());
        assertNotNull(result.getAddress());
        assertEquals("Sample Street", result.getAddress().getStreetName());
        verify(userRepo, times(1)).findById(1L);
    }

    @Test
    void testGetUserByID_UserNotFound() {
        when(userRepo.findById(1L)).thenReturn(Optional.empty());

        UserNotFoundException exception = assertThrows(UserNotFoundException.class, () -> userUseCase.GetUserByID(1L));

        assertEquals("404 NOT_FOUND \"User not found with ID: 1\"", exception.getMessage());
    }

    @Test
    void testGetAllUser_ShouldThrowBadRequestException() {
        // Arrange
        when(userRepo.findAll()).thenThrow(new BadRequestException("Request fail"));

        // Act & Assert
        BadRequestException exception = assertThrows(BadRequestException.class, () -> userUseCase.getAllUser());
        assertEquals("400 BAD_REQUEST \"Request fail\"", exception.getMessage());
    }

    @Test
    void testUpdateUserAddress_Success() {
        // Arrange
        when(userRepo.findById(1L)).thenReturn(Optional.of(userEntity));
        when(addressRepo.findById(1L)).thenReturn(Optional.of(addressEntity));

        // Act
        userUseCase.updateUserAddress(1L, 1L);

        // Assert
        verify(userRepo, times(1)).findById(1L);
        verify(addressRepo, times(1)).findById(1L);
        verify(userRepo, times(1)).save(userEntity);
        assertEquals(addressEntity, userEntity.getAddressEntity());
    }

    @Test
    void testUpdateUserAddress_UserNotFound() {
        // Arrange
        when(userRepo.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(UserNotFoundException.class, () -> userUseCase.updateUserAddress(1L, 1L));
        verify(userRepo, times(1)).findById(1L);
        verify(addressRepo, never()).findById(anyLong());
        verify(userRepo, never()).save(any(UserEntity.class));
    }

    @Test
    void testUpdateUserAddress_AddressNotFound() {
        // Arrange
        when(userRepo.findById(1L)).thenReturn(Optional.of(userEntity));
        when(addressRepo.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(AddressNotFoundException.class, () -> userUseCase.updateUserAddress(1L, 1L));
        verify(userRepo, times(1)).findById(1L);
        verify(addressRepo, times(1)).findById(1L);
        verify(userRepo, never()).save(any(UserEntity.class));
    }
}
