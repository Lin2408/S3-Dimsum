package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.business.DTO.CategoryRequest;

import java.util.List;
public interface CategoryUseCase {
    CategoryResponse createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Long categoryId, CategoryRequest request);

    void deleteCategory(Long categoryId);

    CategoryResponse getCategoryById(Long categoryId);

    List<CategoryResponse> getAllCategories();

}
