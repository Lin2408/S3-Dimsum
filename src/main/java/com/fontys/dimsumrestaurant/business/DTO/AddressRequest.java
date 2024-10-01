package com.fontys.dimsumrestaurant.business.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AddressRequest {
    @NotBlank(message = "Post code is required")
    private String postCode;

    @NotBlank(message = "City is required")
    private String city;

    @NotBlank(message = "Street name is required")
    private String streetName;

    @Min(value = 1, message = "Street number must be greater than 0")
    private long streetNumber;
}
