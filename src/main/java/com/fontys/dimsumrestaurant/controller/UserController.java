package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserRequest;
import com.fontys.dimsumrestaurant.business.UserUseCase;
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

//    @PatchMapping("/{userId}/address/{addressId}")
//    public ResponseEntity<UserResponse> updateUserAddressId(
//            @PathVariable long userId,
//            @PathVariable long addressId) {
//        try {
//            UserResponse updatedUser = userUseCase.updateUserAddressId(userId, addressId);
//            return ResponseEntity.ok(updatedUser);
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.notFound().build();
//        }
//    }



}
