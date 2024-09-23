package com.fontys.dimsumrestaurant.persistence;

import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<AddressEntity,Long> {
}
