package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.UserRequest;
import com.fontys.dimsumrestaurant.business.DTO.UserResponse;

import java.util.List;

public interface UserUseCase {

    List<UserResponse> getAllUser();

//    UserResponse CreateUser(UserRequest request);

    void DeleteUser(long id);

    UserResponse GetUserByID(long id);

    UserResponse updateUserAddressId(long userid, long addressid);


}