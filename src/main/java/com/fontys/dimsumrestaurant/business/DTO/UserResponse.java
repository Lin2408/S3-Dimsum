package com.fontys.dimsumrestaurant.business.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private long userId;
    private String userName;
    private String email;
    private long phoneNumber;
    private AddressResponse address;
}
