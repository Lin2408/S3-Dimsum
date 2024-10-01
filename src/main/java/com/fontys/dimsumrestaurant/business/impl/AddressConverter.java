package com.fontys.dimsumrestaurant.business.impl;


import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;

final class AddressConverter {
    public static AddressResponse convert(AddressEntity address){
        return  AddressResponse.builder()
                .addressID(address.getId())
                .postCode(address.getPostcode())
                .city(address.getCity())
                .streetName(address.getStreetname())
                .streetNumber(address.getStreetnumber())
                .build();
    }
    public AddressResponse converttest(AddressEntity address){
        return  AddressResponse.builder()
                .addressID(address.getId())
                .postCode(address.getPostcode())
                .city(address.getCity())
                .streetName(address.getStreetname())
                .streetNumber(address.getStreetnumber())
                .build();
    }

}
