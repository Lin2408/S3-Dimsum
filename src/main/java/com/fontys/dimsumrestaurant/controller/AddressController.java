package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.AddressUseCase;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.DTO.AddressRequest;
import com.fontys.dimsumrestaurant.business.DTO.AddressResponse;
import com.fontys.dimsumrestaurant.business.exception.UnauthorizedAccessException;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Address")
@AllArgsConstructor
public class AddressController {
    private final AddressUseCase addressUseCase;


    @PostMapping
    public ResponseEntity<AddressResponse> createAddress(@RequestBody AddressRequest addressRequest) {
        AddressResponse addressResponse = addressUseCase.CreateAddress(addressRequest);
        return new ResponseEntity<>(addressResponse, HttpStatus.CREATED);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteAddress(@PathVariable long id){
        addressUseCase.DeleteAddress(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<AddressResponse> getAddressById(@PathVariable long id) {
        try {
            AddressResponse addressResponse = addressUseCase.GetAddressByID(id);
            return ResponseEntity.ok(addressResponse);
        } catch (AddressNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<AddressResponse> updateAddress(
            @PathVariable long id,
            @RequestParam long userId,
            @RequestBody @Valid AddressRequest request
    ) {
        try {
            AddressResponse response = addressUseCase.UpdateAddress(id, userId, request);
            return ResponseEntity.ok(response);
        } catch (AddressNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (UnauthorizedAccessException e) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
    }
}
