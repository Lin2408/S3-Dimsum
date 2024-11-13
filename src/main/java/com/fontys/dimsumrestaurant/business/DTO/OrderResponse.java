package com.fontys.dimsumrestaurant.business.DTO;

import com.fontys.dimsumrestaurant.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fontys.dimsumrestaurant.domain.Status;

import java.util.Date;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class OrderResponse {
    private long orderID;
    private UserResponse userResponse;
    private List<OrderItemResponse> items;
    private double totalPrice;
    private Status status;
    private Date orderDate;
}
