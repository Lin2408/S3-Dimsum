package com.fontys.dimsumrestaurant.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Order {
    private long orderID;
    private long userID;
    private List<OrderItem> items;
    private double totalPrice;
    private Status status;
    private Date orderDate;
}
