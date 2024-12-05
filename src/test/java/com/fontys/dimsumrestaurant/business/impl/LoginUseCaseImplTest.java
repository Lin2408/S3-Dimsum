package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.exception.InvalidCredentialsException;
import com.fontys.dimsumrestaurant.business.DTO.LoginRequest;
import com.fontys.dimsumrestaurant.business.DTO.LoginResponse;
import com.fontys.dimsumrestaurant.business.impl.LoginUseCaseImpl;
import com.fontys.dimsumrestaurant.persistence.UserRepo;
import com.fontys.dimsumrestaurant.persistence.entity.RoleEnum;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import com.fontys.dimsumrestaurant.configuration.token.AccessTokenEncoder;
import com.fontys.dimsumrestaurant.configuration.token.impl.AccessTokenImpl;
import com.fontys.dimsumrestaurant.persistence.entity.UserRoleEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)  // Ensure Mockito is used
class LoginUseCaseImplTest {

    @Mock
    private UserRepo userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private AccessTokenEncoder accessTokenEncoder;

    @InjectMocks
    private LoginUseCaseImpl loginUseCase;

    @Test
    void testLogin_UserNotFound() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("username", "password");
        when(userRepository.findByName("username")).thenReturn(null);

        // Act & Assert
        InvalidCredentialsException exception = assertThrows(InvalidCredentialsException.class, () -> loginUseCase.login(loginRequest));
        assertEquals("400 BAD_REQUEST \"INVALID_CREDENTIALS\"", exception.getMessage());  // Expecting the full error message
    }


    @Test
    void testLogin_PasswordMismatch() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("username", "password");
        UserEntity userEntity = new UserEntity();
        userEntity.setName("username");
        userEntity.setPassword("encodedPassword");

        when(userRepository.findByName("username")).thenReturn(userEntity);
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(false);

        // Act & Assert
        InvalidCredentialsException exception = assertThrows(InvalidCredentialsException.class, () -> loginUseCase.login(loginRequest));

        // Assert the full error message including the HTTP status
        assertEquals("400 BAD_REQUEST \"INVALID_CREDENTIALS\"", exception.getMessage());
    }





    @Test
    void testLogin_SuccessfulLogin() {
        // Arrange
        LoginRequest loginRequest = new LoginRequest("username", "password");
        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setName("username");
        userEntity.setPassword("encodedPassword");

        // Initialize roles to prevent NullPointerException
        UserRoleEntity userRoleEntity = UserRoleEntity.builder()
                .role(RoleEnum.CUSTOMER)
                .build();
        userEntity.setUserRoles(Set.of(userRoleEntity)); // Set roles to a valid non-null Set

        // Mock behavior
        when(userRepository.findByName("username")).thenReturn(userEntity);
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(true);  // Password matches

        // Mock token generation
        String expectedToken = "mockedAccessToken";
        when(accessTokenEncoder.encode(any(AccessTokenImpl.class))).thenReturn(expectedToken);

        // Act
        LoginResponse loginResponse = loginUseCase.login(loginRequest);

        // Assert
        assertNotNull(loginResponse);  // Check that the login response is not null
        assertEquals(expectedToken, loginResponse.getAccessToken());  // Ensure the correct token is returned

        // Verify that the mocks were used correctly
        verify(userRepository, times(1)).findByName("username");
        verify(passwordEncoder, times(1)).matches("password", "encodedPassword");
        verify(accessTokenEncoder, times(1)).encode(any(AccessTokenImpl.class));
    }


}
