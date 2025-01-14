package com.fontys.dimsumrestaurant.controller;

import com.fontys.dimsumrestaurant.business.CategoryUseCase;
import com.fontys.dimsumrestaurant.business.DTO.CategoryRequest;
import com.fontys.dimsumrestaurant.business.DTO.CategoryResponse;
import com.fontys.dimsumrestaurant.configuration.token.impl.AccessTokenEncoderDecoderImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.mockito.Mockito.*;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@WebMvcTest(CategoryController.class)
@Import({AccessTokenEncoderDecoderImpl.class})

class CategoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CategoryUseCase categoryUseCaseMock;
    @WithMockUser(username = "adminUser", roles = {"ADMIN"})
    @Test
    void createCategory_shouldReturnCreated_WhenRequestValid() throws Exception {
        CategoryResponse mockResponse = new CategoryResponse(1L, "Appetizers", Collections.emptyList());

        when(categoryUseCaseMock.createCategory(any(CategoryRequest.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(post("/Category")
                        .with(csrf())
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                            "categoryName": "Appetizers"
                        }
                        """))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.categoryId").value(1))
                .andExpect(jsonPath("$.categoryName").value("Appetizers"));

        verify(categoryUseCaseMock).createCategory(any(CategoryRequest.class));
    }



    @WithMockUser(username = "adminUser", roles = {"ADMIN"})
    @Test
    void updateCategory_shouldReturnOk_WhenCategoryExists() throws Exception {
        CategoryResponse mockResponse = new CategoryResponse(1L, "Updated Category", Collections.emptyList());

        when(categoryUseCaseMock.updateCategory(eq(1L), any(CategoryRequest.class)))
                .thenReturn(mockResponse);

        mockMvc.perform(put("/Category/1")
                        .with(csrf())
                        .contentType(APPLICATION_JSON_VALUE)
                        .content("""
                        {
                            "categoryName": "Updated Category"
                        }
                        """))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryName").value("Updated Category"));

        verify(categoryUseCaseMock).updateCategory(eq(1L), any(CategoryRequest.class));
    }

    @WithMockUser(username = "adminUser", roles = {"ADMIN"})
    @Test
    void deleteCategory_shouldReturnNoContent_WhenCategoryDeleted() throws Exception {
        mockMvc.perform(delete("/Category/1").with(csrf()))
                .andDo(print())
                .andExpect(status().isNoContent());

        verify(categoryUseCaseMock).deleteCategory(1L);
    }

    @WithMockUser(username = "customerUser", roles = {"CUSTOMER"})
    @Test
    void getCategoryById_shouldReturnCategory_WhenCategoryExists() throws Exception {
        CategoryResponse mockResponse = new CategoryResponse(1L, "Appetizers", Collections.emptyList());

        when(categoryUseCaseMock.getCategoryById(1L))
                .thenReturn(mockResponse);

        mockMvc.perform(get("/Category/1").with(csrf()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.categoryName").value("Appetizers"));

        verify(categoryUseCaseMock).getCategoryById(1L);
    }


    @WithMockUser(username = "customerUser", roles = {"CUSTOMER"})
    @Test
    void getAllCategories_shouldReturnListOfCategories() throws Exception {
        CategoryResponse mockResponse1 = new CategoryResponse(1L, "Appetizers", Collections.emptyList());
        CategoryResponse mockResponse2 = new CategoryResponse(2L, "Desserts", Collections.emptyList());

        when(categoryUseCaseMock.getAllCategories())
                .thenReturn(Arrays.asList(mockResponse1, mockResponse2));

        mockMvc.perform(get("/Category").with(csrf()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(2))
                .andExpect(jsonPath("$[0].categoryName").value("Appetizers"))
                .andExpect(jsonPath("$[1].categoryName").value("Desserts"));

        verify(categoryUseCaseMock).getAllCategories();
    }
}