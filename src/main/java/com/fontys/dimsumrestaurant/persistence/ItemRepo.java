package com.fontys.dimsumrestaurant.persistence;

import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
public interface ItemRepo extends JpaRepository<ItemEntity, Long> {

    @Query("SELECT s FROM ItemEntity s WHERE LOWER(s.itemName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<ItemEntity> searchByName(@Param("name") String name);
}
