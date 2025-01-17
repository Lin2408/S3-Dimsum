package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserRequest;
import com.fontys.dimsumrestaurant.business.UserUseCase;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.BadRequestException;
import com.fontys.dimsumrestaurant.business.exception.UserNotFoundException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Users")
@AllArgsConstructor
public class UserController {
    private final UserUseCase userUseCase;

    @PostMapping()
    public ResponseEntity<UserResponse> createUser(@RequestBody @Valid UserRequest request) {
        UserResponse response = userUseCase.CreateUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }


    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser(){

        return ResponseEntity.ok(userUseCase.getAllUser());
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable long id){
        userUseCase.DeleteUser(id);
        return  ResponseEntity.noContent().build();
    }

    @GetMapping("{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable long id) {
        try {
            UserResponse userResponse = userUseCase.GetUserByID(id);
            return ResponseEntity.ok(userResponse);
        } catch (UserNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        } catch (BadRequestException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }

    @PutMapping("/{userId}/address/{addressId}")
    public ResponseEntity<Void> updateUserAddress(@PathVariable long userId, @PathVariable long addressId) {
        // Call the service to update the user address
        try {
            userUseCase.updateUserAddress(userId, addressId);
            return ResponseEntity.ok().build(); // Success response
        } catch (UserNotFoundException | AddressNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build(); // Return 404 for not found exceptions
        } catch (Exception e) {
            return ResponseEntity.badRequest().build(); // Return 400 for other errors
        }
    }




}
