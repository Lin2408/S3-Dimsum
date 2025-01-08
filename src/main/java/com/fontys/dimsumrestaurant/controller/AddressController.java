package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.AddressUseCase;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.annotation.security.RolesAllowed;

@RestController
@RequestMapping("/Address")
@AllArgsConstructor
public class AddressController {
    private final AddressUseCase addressUseCase;


    @PostMapping()
    @RolesAllowed({"ADMIN","CUSTOMER"})
    public ResponseEntity<AddressResponse> createAddress(@RequestBody @Valid AddressRequest request) {
        AddressResponse response = addressUseCase.CreateAddress(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("{id}")
    @RolesAllowed({"ADMIN","CUSTOMER"})
    public ResponseEntity<Void> deleteAddress(@PathVariable long id){
        addressUseCase.DeleteAddress(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    @RolesAllowed({"ADMIN","CUSTOMER"})
    public ResponseEntity<AddressResponse> getAddressById(@PathVariable long id) {
        try {
            AddressResponse addressResponse = addressUseCase.GetAddressByID(id);
            return ResponseEntity.ok(addressResponse);
        } catch (AddressNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/Update/{id}")
    @RolesAllowed({"ADMIN","CUSTOMER"})
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable long id,
            @RequestBody @Valid AddressRequest request
    ) {
        try {
            AddressResponse response = addressUseCase.UpdateAddress(id, request);
            return ResponseEntity.ok(response);
        } catch (AddressNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
