package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.DTO.ItemRequest;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.business.exception.BadRequestException;
import com.fontys.dimsumrestaurant.business.exception.UserNotFoundException;
import com.fontys.dimsumrestaurant.persistence.ItemRepo;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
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

class ItemUseCaseImplTest {

    @Mock
    private ItemRepo itemRepo;

    @Mock
    private CategoryRepo categoryRepo;

    @InjectMocks
    private ItemUseCaseImpl itemUseCase;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void createItem() {
        ItemRequest request = ItemRequest.builder()
                .itemName("Dim Sum")
                .description("Delicious steamed dumplings")
                .price(5.99)
                .categoryId(1L)
                .build();

        CategoryEntity category = new CategoryEntity();
        category.setId(1L);

        ItemEntity savedItem = ItemEntity.builder()
                .itemName(request.getItemName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(category)
                .build();

        when(categoryRepo.findById(request.getCategoryId())).thenReturn(Optional.of(category));
        when(itemRepo.save(any(ItemEntity.class))).thenReturn(savedItem);

        ItemResponse response = itemUseCase.CreateItem(request);

        assertNotNull(response);
        assertEquals(request.getItemName(), response.getItemName());
        assertEquals(request.getDescription(), response.getDescription());
        assertEquals(request.getPrice(), response.getPrice(), 0.01);
        verify(itemRepo, times(1)).save(any(ItemEntity.class));
    }

    @Test
    void testCreateItem_CategoryNotFound() {
        ItemRequest request = ItemRequest.builder()
                .itemName("Dim Sum")
                .description("Delicious steamed dumplings")
                .price(5.99)
                .categoryId(999L)
                .build();

        when(categoryRepo.findById(request.getCategoryId())).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> itemUseCase.CreateItem(request));
        verify(itemRepo, never()).save(any(ItemEntity.class));
    }

    @Test
    void getAllItem() {
        CategoryEntity category = new CategoryEntity();
        category.setId(1L);

        ItemEntity item1 = ItemEntity.builder()
                .itemName("Item 1")
                .description("Description 1")
                .price(3.99)
                .category(category)
                .build();

        ItemEntity item2 = ItemEntity.builder()
                .itemName("Item 2")
                .description("Description 2")
                .price(6.99)
                .category(category)
                .build();

        when(itemRepo.findAll()).thenReturn(List.of(item1, item2));

        List<ItemResponse> items = itemUseCase.getAllItem();

        assertEquals(2, items.size());
        assertEquals("Item 1", items.get(0).getItemName());
        assertEquals("Item 2", items.get(1).getItemName());
        verify(itemRepo, times(1)).findAll();
    }

    @Test
    void getById() {
        long itemId = 1L;

        CategoryEntity category = new CategoryEntity();
        category.setId(1L);

        ItemEntity item = ItemEntity.builder()
                .itemName("Item 1")
                .description("Description 1")
                .price(3.99)
                .category(category)
                .build();

        when(itemRepo.findById(itemId)).thenReturn(Optional.of(item));

        ItemResponse response = itemUseCase.getById(itemId);

        assertNotNull(response);
        assertEquals("Item 1", response.getItemName());
        verify(itemRepo, times(1)).findById(itemId);
    }

    @Test
    void testGetItemById_ItemNotFound() {
        long itemId = 999L;

        when(itemRepo.findById(itemId)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> itemUseCase.getById(itemId));
        verify(itemRepo, times(1)).findById(itemId);
    }

    @Test
    void deleteItem() {
        long itemId = 1L;

        doNothing().when(itemRepo).deleteById(itemId);

        itemUseCase.DeleteItem(itemId);

        verify(itemRepo, times(1)).deleteById(itemId);
    }

    @Test
    void searchByName() {
        String name = "Item";

        CategoryEntity category = new CategoryEntity();
        category.setId(1L);

        ItemEntity item1 = ItemEntity.builder()
                .itemName("Item 1")
                .description("Description 1")
                .price(3.99)
                .category(category)
                .build();

        ItemEntity item2 = ItemEntity.builder()
                .itemName("Item 2")
                .description("Description 2")
                .price(6.99)
                .category(category)
                .build();

        when(itemRepo.searchByName(name)).thenReturn(List.of(item1, item2));

        List<ItemResponse> items = itemUseCase.searchByName(name);

        assertEquals(2, items.size());
        verify(itemRepo, times(1)).searchByName(name);
    }

    @Test
    public void testUpdateItem_Success() {
        // Arrange
        long itemId = 1L;
        ItemRequest request = new ItemRequest("Updated Item", "Updated Description", 10.99, 2L);
        ItemEntity existingItem = new ItemEntity();
        existingItem.setId(itemId);
        existingItem.setItemName("Old Item");
        existingItem.setDescription("Old Description");
        existingItem.setPrice(9.99);

        CategoryEntity existingCategory = new CategoryEntity();
        existingCategory.setId(2L);

        when(itemRepo.findById(itemId)).thenReturn(Optional.of(existingItem));
        when(categoryRepo.findById(request.getCategoryId())).thenReturn(Optional.of(existingCategory));
        when(itemRepo.save(any(ItemEntity.class))).thenReturn(existingItem);

        // Act
        ItemResponse response = itemUseCase.updateItem(itemId, request);

        // Assert
        assertEquals("Updated Item", response.getItemName());
        assertEquals("Updated Description", response.getDescription());
        assertEquals(10.99, response.getPrice());
        assertEquals(2L, response.getCategoryResponse().getCategoryId());
        verify(itemRepo).findById(itemId);
        verify(itemRepo).save(existingItem);
    }




}