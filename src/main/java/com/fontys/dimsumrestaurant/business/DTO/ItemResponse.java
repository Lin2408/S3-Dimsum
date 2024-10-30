package com.fontys.dimsumrestaurant.business.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ItemResponse {
    private Long itemId;
    private String itemName;
    private String description;
    private double price;
    private CategoryResponse categoryResponse;
}
