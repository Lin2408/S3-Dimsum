package com.fontys.dimsumrestaurant.business.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressResponse {
    private long addressID;
    private String postCode;
    private String city;
    private String streetName;
    private long streetNumber;
}
