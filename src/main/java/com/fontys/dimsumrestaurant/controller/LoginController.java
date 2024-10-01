//package com.fontys.dimsumrestaurant.controller;
//
//import com.fontys.dimsumrestaurant.business.LoginUseCase;
//import com.fontys.dimsumrestaurant.business.DTO.LoginRequest;
//import com.fontys.dimsumrestaurant.business.DTO.LoginResponse;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@RequestMapping("/usertokens")
//@RequiredArgsConstructor
//public class LoginController {
//
//    private final LoginUseCase loginUseCase;
//
//    @PostMapping
//    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest) {
//        LoginResponse loginResponse = loginUseCase.login(loginRequest);
//        return ResponseEntity.status(HttpStatus.CREATED).body(loginResponse);
//    }
//}
