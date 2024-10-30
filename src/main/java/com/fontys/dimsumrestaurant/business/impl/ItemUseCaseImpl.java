package com.fontys.dimsumrestaurant.business.impl;

import com.fontys.dimsumrestaurant.business.ItemUseCase;
import com.fontys.dimsumrestaurant.business.exception.BadRequestException;
import com.fontys.dimsumrestaurant.business.exception.UserNotFoundException;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;
import com.fontys.dimsumrestaurant.business.DTO.ItemRequest;
import com.fontys.dimsumrestaurant.persistence.ItemRepo;
import com.fontys.dimsumrestaurant.persistence.CategoryRepo;
import com.fontys.dimsumrestaurant.persistence.entity.AddressEntity;
import com.fontys.dimsumrestaurant.persistence.entity.ItemEntity;
import com.fontys.dimsumrestaurant.persistence.entity.CategoryEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ItemUseCaseImpl implements ItemUseCase {
    private final ItemRepo itemRepo;
    private final CategoryRepo categoryRepo;

    @Override
    public ItemResponse CreateItem(ItemRequest request) {
        Optional<CategoryEntity> categoryOptional = categoryRepo.findById(request.getCategoryId());

        if (categoryOptional.isEmpty()) {
            throw new IllegalArgumentException("Category not found with id: " + request.getCategoryId());
        }

        CategoryEntity category = categoryOptional.get();

        ItemEntity entity = ItemEntity.builder()
                .itemName(request.getItemName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(category)
                .build();

        itemRepo.save(entity);

        return ItemConverter.convert(entity);
    }

    @Override
    public List<ItemResponse> getAllItem() {
        List<ItemEntity> itemEntities = itemRepo.findAll();
        return itemEntities.stream()
                .map(ItemConverter::convert)
                .collect(Collectors.toList());
    }

    @Override
    public ItemResponse getById(long id) {
        try {
            Optional<ItemEntity> itemOptional = itemRepo.findById(id);

            if (itemOptional.isPresent()) {
                ItemEntity itemEntity = itemOptional.get();
                return ItemConverter.convert(itemEntity);
            } else {
                throw new UserNotFoundException("User not found with ID: " + id);
            }
        } catch (BadRequestException e) {
            throw new BadRequestException("Request fail");
        }
    }

    @Override
    public void DeleteItem(long id) {
        itemRepo.deleteById(id);
    }

    @Override
    public List<ItemResponse> searchByName(String name) {
        List<ItemEntity> itemEntities = itemRepo.searchByName(name);
        return itemEntities.stream()
                .map(ItemConverter::convert)
                .collect(Collectors.toList());
    }

    @Override
    public ItemResponse updateItem(long id, ItemRequest request) {
        Optional<ItemEntity> itemOptional = itemRepo.findById(id);

        if (itemOptional.isEmpty()) {
            throw new UserNotFoundException("Item not found with ID: " + id);
        }

        ItemEntity itemEntity = itemOptional.get();

        itemEntity.setItemName(request.getItemName());
        itemEntity.setDescription(request.getDescription());
        itemEntity.setPrice(request.getPrice());

        if (request.getCategoryId() != null) {
            Optional<CategoryEntity> categoryOptional = categoryRepo.findById(request.getCategoryId());
            if (categoryOptional.isPresent()) {
                itemEntity.setCategory(categoryOptional.get());
            }
        }

        itemRepo.save(itemEntity);
        return ItemConverter.convert(itemEntity);
    }

}
