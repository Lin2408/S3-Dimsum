package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.CategoryUseCase;
import com.fontys.dimsumrestaurant.business.DTO.CategoryRequest;
import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

import java.util.Optional;

import java.util.List;
@Service
@AllArgsConstructor
public class CategoryUseCaseImpl implements CategoryUseCase {
    private final CategoryRepo categoryRepo;
    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        CategoryEntity entity = CategoryEntity.builder()
                .categoryName(request.getCategoryName())
                .build();
        categoryRepo.save(entity);

        System.out.println("Created CategoryEntity with ID: " + entity.getId());

        return CategoryConverter.convert(entity);
    }

    @Override
    public CategoryResponse updateCategory(Long categoryId, CategoryRequest request) {

        Optional<CategoryEntity> categoryEntityOptional = categoryRepo.findById(categoryId);

        if (categoryEntityOptional.isPresent()) {
            CategoryEntity categoryEntity = categoryEntityOptional.get();
            categoryEntity.setCategoryName(request.getCategoryName());

            categoryRepo.save(categoryEntity);

            return CategoryConverter.convert(categoryEntity);
        } else {
            throw new RuntimeException("Category with ID " + categoryId + " not found.");
        }
    }

    @Override
    public void deleteCategory(Long categoryId) {

        Optional<CategoryEntity> categoryEntityOptional = categoryRepo.findById(categoryId);

        if (categoryEntityOptional.isPresent()) {
            categoryRepo.deleteById(categoryId);
        } else {
            throw new RuntimeException("Category with ID " + categoryId + " not found.");
        }
    }

    @Override
    public CategoryResponse getCategoryById(Long categoryId) {

        Optional<CategoryEntity> categoryEntityOptional = categoryRepo.findById(categoryId);

        if (categoryEntityOptional.isPresent()) {
            return CategoryConverter.convert(categoryEntityOptional.get());
        } else {
            throw new RuntimeException("Category with ID " + categoryId + " not found.");
        }
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        List<CategoryEntity> categoryEntities = categoryRepo.findAll();
        return categoryEntities.stream()
                .map(CategoryConverter::convert)
                .collect(Collectors.toList());
    }

}
