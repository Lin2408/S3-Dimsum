package com.fontys.dimsumrestaurant.business.DTO;

import com.fontys.dimsumrestaurant.domain.Item;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemRequest {

    @NotNull(message = "Item cannot be null")
    private Item item;  // Using the domain Item class

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @Min(value = 0, message = "Subtotal price must be a positive value")
    private double subtotalPrice;
}
