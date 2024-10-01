package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;

public class UserConverter {
    public static UserResponse convert(UserEntity user){
        return UserResponse.builder()
                .userName(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhonenumber())
                .addressID((user.getAddressid()))
                .build();

    }

    public UserResponse convertTest(UserEntity user){
        return UserResponse.builder()
                .userName(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhonenumber())
                .addressID((user.getAddressid()))
                .build();

    }
}
