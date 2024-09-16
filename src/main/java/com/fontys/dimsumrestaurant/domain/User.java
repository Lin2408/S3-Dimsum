package com.fontys.dimsumrestaurant.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class User {
    private long userID;
    private String userName;
    private String email;
    private String password;
    private long phoneNumber;
    private Address address;
}