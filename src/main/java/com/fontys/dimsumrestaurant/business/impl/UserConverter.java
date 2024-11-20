package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;

public class UserConverter {
    public static UserResponse convert(UserEntity user){

//        Set<RoleEnum> roles = user.getUserRoles().stream()
//                .map(UserRoleEntity::getRole)
//                .collect(Collectors.toSet());
        return UserResponse.builder()
                .userName(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhonenumber())
                .address(AddressConverter.convert(user.getAddressEntity()))
//                .roles(roles)
                .build();
    }

    public UserResponse convertTest(UserEntity user){
        return UserResponse.builder()
                .userName(user.getName())
                .email(user.getEmail())
                .phoneNumber(user.getPhonenumber())
                .address(AddressConverter.convert(user.getAddressEntity()))
                .build();

    }
}
