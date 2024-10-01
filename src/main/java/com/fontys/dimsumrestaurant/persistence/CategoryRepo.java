package com.fontys.dimsumrestaurant.persistence;

import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CategoryRepo extends JpaRepository<CategoryEntity, Long> {
}
