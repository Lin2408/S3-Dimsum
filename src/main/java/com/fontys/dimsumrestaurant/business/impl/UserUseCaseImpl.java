package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.UserUseCase;
import com.fontys.dimsumrestaurant.business.exception.BadRequestException;
import com.fontys.dimsumrestaurant.business.exception.UserNotFoundException;
import com.fontys.dimsumrestaurant.business.exception.AddressNotFoundException;
import com.fontys.dimsumrestaurant.business.DTO.UserResponse;
import com.fontys.dimsumrestaurant.business.DTO.UserRequest;
import com.fontys.dimsumrestaurant.persistence.AddressRepo;
import com.fontys.dimsumrestaurant.persistence.UserRepo;
import com.fontys.dimsumrestaurant.persistence.entity.RoleEnum;
import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.fontys.dimsumrestaurant.persistence.entity.UserRoleEntity;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
public class UserUseCaseImpl implements UserUseCase {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AddressRepo addressRepo;

    @Override
    public List<UserResponse> getAllUser() {
        try {
            List<UserResponse> result = new ArrayList<>();
            List<UserEntity> queryResult = userRepo.findAll();

            queryResult.forEach(i -> {
                result.add(UserConverter.convert(i));
            });
            return result;
        } catch (BadRequestException e) {
            throw new BadRequestException("Request fail");
        }


    }


    @Override
    public UserResponse CreateUser(UserRequest request) {
        UserEntity savedEntity = saveNewUser(request);

        UserRoleEntity userRole = UserRoleEntity.builder()
                .user(savedEntity)
                .role(RoleEnum.CUSTOMER)
                .build();

        savedEntity.setUserRoles(Set.of(userRole));

        userRepo.save(savedEntity);

        return UserConverter.convert(savedEntity);
    }


    private UserEntity saveNewUser(UserRequest request) {
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        AddressEntity addressEntity = null;
        if (request.getAddressID() != 0) {
            addressEntity = addressRepo.findById(request.getAddressID())
                    .orElseThrow(() -> new RuntimeException("Address not found"));
        }

        UserEntity entity = UserEntity.builder()
                .email(request.getEmail())
                .password(encodedPassword)
                .name(request.getUserName())
                .phonenumber(request.getPhoneNumber())
                .addressEntity(addressEntity)
                .build();

        return entity;
    }



    @Override
    public void DeleteUser(long id) {
        userRepo.deleteById(id);
    }

    @Override
    public UserResponse GetUserByID(long id) {
        try {
            Optional<UserEntity> userOptional = userRepo.findById(id);

            if (userOptional.isPresent()) {
                UserEntity userEntity = userOptional.get();
                return UserConverter.convert(userEntity);
            } else {
                throw new UserNotFoundException("User not found with ID: " + id);
            }
        } catch (BadRequestException e) {
            throw new BadRequestException("Request fail");
        }
    }

    @Override
    public void updateUserAddress(long userId, long addressId) {
        UserEntity user = userRepo.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        AddressEntity address = addressRepo.findById(addressId)
                .orElseThrow(() -> new AddressNotFoundException("Address not found"));

        user.setAddressEntity(address);
        userRepo.save(user);
    }


}
