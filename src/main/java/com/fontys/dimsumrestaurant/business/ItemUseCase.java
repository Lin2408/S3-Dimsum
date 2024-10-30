package com.fontys.dimsumrestaurant.business;

import com.fontys.dimsumrestaurant.business.DTO.ItemRequest;
import com.fontys.dimsumrestaurant.business.DTO.ItemResponse;

import java.util.List;
public interface ItemUseCase {

    ItemResponse CreateItem(ItemRequest request);

    List<ItemResponse> getAllItem();
    ItemResponse getById(long id);

    void DeleteItem(long id);

    List<ItemResponse> searchByName(String name);

    ItemResponse updateItem(long id, ItemRequest request);
}
