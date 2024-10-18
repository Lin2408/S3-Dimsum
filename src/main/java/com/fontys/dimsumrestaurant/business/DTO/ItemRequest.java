package com.fontys.dimsumrestaurant.business.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ItemRequest {

    @NotBlank(message = "Item name cannot be blank")
    @Length(max = 100, message = "Item name cannot exceed 100 characters")
    private String itemName;

    @NotBlank(message = "Description cannot be blank")
    @Length(max = 255, message = "Description cannot exceed 255 characters")
    private String description;


    @NotNull(message = "Price cannot be null")
    @Min(value = 0, message = "Price must be a positive value")
    private double price;

    @NotNull(message = "Category ID cannot be null")
    private Long categoryId;
}
