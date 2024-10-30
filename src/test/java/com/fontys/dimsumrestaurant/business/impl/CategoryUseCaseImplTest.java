package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.CategoryRequest;
import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CategoryUseCaseImplTest {

    @Mock
    private CategoryRepo categoryRepo;

    @InjectMocks
    private CategoryUseCaseImpl categoryUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void createCategory() {
        CategoryRequest request = CategoryRequest.builder()
                .categoryName("Chinese Food")
                .build();

        CategoryEntity savedCategory = CategoryEntity.builder()
                .id(1L)
                .categoryName("Chinese Food")
                .build();

        when(categoryRepo.save(any(CategoryEntity.class))).thenReturn(savedCategory);

        CategoryResponse response = categoryUseCase.createCategory(request);

        assertNotNull(response);
        assertEquals(request.getCategoryName(), response.getCategoryName());
        verify(categoryRepo, times(1)).save(any(CategoryEntity.class));
    }

    @Test
    void updateCategory() {
        Long categoryId = 1L;
        CategoryRequest request = CategoryRequest.builder()
                .categoryName("Updated Category")
                .build();

        CategoryEntity existingCategory = CategoryEntity.builder()
                .id(categoryId)
                .categoryName("Old Category")
                .build();

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.of(existingCategory));
        when(categoryRepo.save(existingCategory)).thenReturn(existingCategory);

        CategoryResponse response = categoryUseCase.updateCategory(categoryId, request);

        assertNotNull(response);
        assertEquals(request.getCategoryName(), response.getCategoryName());
        verify(categoryRepo, times(1)).findById(categoryId);
        verify(categoryRepo, times(1)).save(existingCategory);
    }

    @Test
    void testUpdateCategory_CategoryNotFound() {
        Long categoryId = 999L;
        CategoryRequest request = CategoryRequest.builder()
                .categoryName("Non-existent Category")
                .build();

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> categoryUseCase.updateCategory(categoryId, request));
        verify(categoryRepo, times(1)).findById(categoryId);
        verify(categoryRepo, never()).save(any(CategoryEntity.class));
    }

    @Test
    void deleteCategory() {
        Long categoryId = 1L;
        CategoryEntity category = new CategoryEntity();
        category.setId(categoryId);

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.of(category));
        doNothing().when(categoryRepo).deleteById(categoryId);

        categoryUseCase.deleteCategory(categoryId);

        verify(categoryRepo, times(1)).findById(categoryId);
        verify(categoryRepo, times(1)).deleteById(categoryId);
    }

    @Test
    void testDeleteCategory_CategoryNotFound() {
        Long categoryId = 999L;

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> categoryUseCase.deleteCategory(categoryId));
        verify(categoryRepo, times(1)).findById(categoryId);
        verify(categoryRepo, never()).deleteById(anyLong());
    }

    @Test
    void getCategoryById() {
        Long categoryId = 1L;
        CategoryEntity category = CategoryEntity.builder()
                .id(categoryId)
                .categoryName("Chinese Food")
                .build();

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.of(category));

        CategoryResponse response = categoryUseCase.getCategoryById(categoryId);

        assertNotNull(response);
        assertEquals("Chinese Food", response.getCategoryName());
        verify(categoryRepo, times(1)).findById(categoryId);
    }

    @Test
    void testGetCategoryById_CategoryNotFound() {
        Long categoryId = 999L;

        when(categoryRepo.findById(categoryId)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> categoryUseCase.getCategoryById(categoryId));
        verify(categoryRepo, times(1)).findById(categoryId);
    }

    @Test
    void getAllCategories() {
        CategoryEntity category1 = CategoryEntity.builder()
                .id(1L)
                .categoryName("Chinese Food")
                .build();

        CategoryEntity category2 = CategoryEntity.builder()
                .id(2L)
                .categoryName("Japanese Food")
                .build();

        when(categoryRepo.findAll()).thenReturn(List.of(category1, category2));

        List<CategoryResponse> categories = categoryUseCase.getAllCategories();

        assertEquals(2, categories.size());
        assertEquals("Chinese Food", categories.get(0).getCategoryName());
        assertEquals("Japanese Food", categories.get(1).getCategoryName());
        verify(categoryRepo, times(1)).findAll();
    }
}