package com.fontys.dimsumrestaurant.persistence;

import com.fontys.dimsumrestaurant.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Long> {
    UserEntity findByName(String username);

}
