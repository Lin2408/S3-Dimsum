package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.LoginRequest;
import com.fontys.dimsumrestaurant.business.DTO.LoginResponse;

public interface LoginUseCase {
    LoginResponse login(LoginRequest loginRequest);
}
