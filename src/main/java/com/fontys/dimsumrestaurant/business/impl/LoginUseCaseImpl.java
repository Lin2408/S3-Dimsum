//package com.fontys.dimsumrestaurant.business.impl;
//
//import com.fontys.dimsumrestaurant.business.LoginUseCase;
//import com.fontys.dimsumrestaurant.business.exception.InvalidCredentialsException;
////import com.fontys.dimsumrestaurant.configuration.security.token.AccessTokenEncoder;
////import com.fontys.dimsumrestaurant.configuration.security.token.impl.AccessTokenImpl;
//import com.fontys.dimsumrestaurant.business.DTO.LoginRequest;
//import com.fontys.dimsumrestaurant.business.DTO.LoginResponse;
//import com.fontys.dimsumrestaurant.persistence.UserRepo;
//import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
//import lombok.AllArgsConstructor;
////import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//@AllArgsConstructor
//public class LoginUseCaseImpl implements LoginUseCase {
//    private final UserRepo userRepository;
////    private final PasswordEncoder passwordEncoder;
////    private final AccessTokenEncoder accessTokenEncoder;
//
//    @Override
//    public LoginResponse login(LoginRequest loginRequest) {
//        UserEntity user = userRepository.findByName(loginRequest.getUsername());
//        if (user == null) {
//            throw new InvalidCredentialsException();
//        }
//
//        if (!matchesPassword(loginRequest.getPassword(), user.getPassword())) {
//            throw new InvalidCredentialsException();
//        }
//
//        String accessToken = generateAccessToken(user);
//        return LoginResponse.builder().accessToken(accessToken).build();
//    }
//
//    private boolean matchesPassword(String rawPassword, String encodedPassword) {
//        return false;
//         //return passwordEncoder.matches(rawPassword, encodedPassword);
//    }
//
//    private String generateAccessToken(UserEntity user) {
////        Long userId = user.getId();
////        List<String> roles = user.getUserRoles().stream()
////                .map(userRole -> userRole.getRole().toString())
////                .toList();
////
////        return accessTokenEncoder.encode(
////                new AccessTokenImpl(user.getName(), userId, roles));
//    }
//
//}
