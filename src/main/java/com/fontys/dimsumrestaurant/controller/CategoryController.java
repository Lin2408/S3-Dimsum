package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.CategoryUseCase;
import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.business.DTO.CategoryRequest;
import com.fontys.dimsumrestaurant.business.DTO.ItemRequest;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Category")
@AllArgsConstructor
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*")
public class CategoryController {
private final CategoryUseCase categoryUseCase;

    @PostMapping()
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<CategoryResponse> createCategory(@RequestBody @Valid CategoryRequest request) {
        CategoryResponse response = categoryUseCase.createCategory(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{categoryId}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable Long categoryId,
            @RequestBody @Valid CategoryRequest request) {
        CategoryResponse response = categoryUseCase.updateCategory(categoryId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{categoryId}")
    @RolesAllowed({"ADMIN"})
    public ResponseEntity<Void> deleteCategory(@PathVariable Long categoryId) {
        categoryUseCase.deleteCategory(categoryId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/{categoryId}")
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long categoryId) {
        CategoryResponse response = categoryUseCase.getCategoryById(categoryId);
        return ResponseEntity.ok(response);
    }

    @GetMapping()
    @RolesAllowed({"ADMIN", "CUSTOMER"})
    public ResponseEntity<List<CategoryResponse>> getAllCategories() {
        List<CategoryResponse> categories = categoryUseCase.getAllCategories();
        return ResponseEntity.ok(categories);
    }

}
