package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.AddressUseCase;
import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.UnauthorizedAccessException;
import com.fontys.dimsumrestaurant.persistence.AddressRepo;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class AddressUseCaseImpl implements AddressUseCase {
    private final AddressRepo addressRepo;
    @Override
    public AddressResponse CreateAddress(AddressRequest request) {
        AddressEntity entity = AddressEntity.builder()
                .postcode(request.getPostCode())
                .city(request.getCity())
                .streetname(request.getStreetName())
                .streetnumber(request.getStreetNumber())
                .build();
        addressRepo.save(entity);

        return AddressConverter.convert(entity);
    }

    @Override
    public void DeleteAddress(long id) {
        addressRepo.deleteById(id);
    }

    @Override
    public AddressResponse GetAddressByID(long id) {
        Optional<AddressEntity> addressOptional = addressRepo.findById(id);

        if (addressOptional.isPresent()) {
            AddressEntity addressEntity = addressOptional.get();
            return AddressConverter.convert(addressEntity);
        } else {
            throw new AddressNotFoundException("Address not found with ID: " + id);
        }
    }

    @Override
    public AddressResponse UpdateAddress(long addressId, long userId, AddressRequest request) {
        Optional<AddressEntity> addressOptional = addressRepo.findById(addressId);

        if (addressOptional.isPresent()) {
            AddressEntity addressEntity = addressOptional.get();

            if (addressEntity.getUserEntity().getId() != userId) {
                throw new UnauthorizedAccessException("You are not authorized to update this address.");
            }

            addressEntity.setPostcode(request.getPostCode());
            addressEntity.setCity(request.getCity());
            addressEntity.setStreetname(request.getStreetName());
            addressEntity.setStreetnumber(request.getStreetNumber());

            addressRepo.save(addressEntity);
            return AddressConverter.convert(addressEntity);
        } else {
            throw new AddressNotFoundException("Address not found with ID: " + addressId);
        }
    }






}
