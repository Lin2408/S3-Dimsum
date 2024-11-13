package com.fontys.dimsumrestaurant.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItem {
    private long orderitemID;
    private Item item;
    private long quantity;
    private double subtotalprice;
}
