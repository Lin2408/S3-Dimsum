package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;

public interface  AddressUseCase {

    //create address
    AddressResponse CreateAddress(AddressRequest request);

    void DeleteAddress(long id);

    AddressResponse GetAddressByID(long id);

    AddressResponse UpdateAddress(long id, long userId, AddressRequest request);
}
