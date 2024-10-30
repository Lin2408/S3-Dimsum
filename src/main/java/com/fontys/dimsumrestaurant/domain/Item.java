package com.fontys.dimsumrestaurant.domain;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Item {
    private long itemId;
    private String itemName;
    private String description;
    private double price;
    private Category category;
}
