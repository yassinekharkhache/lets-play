package com.zone01.lets_play.Product.Dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProductDto(

    // uuid rules
    @NotBlank(message = "Id is required")
    @Size(min = 36, max = 36, message = "Id must be a valid UUID")
    String Id,
    
    @NotBlank(message = "Name is required")
    @Size(min = 6,max=27, message = "Name must be btween 6 and 27 characters long")
    String name,

    @NotBlank(message = "Description is required")
    @Size(min = 20,max=270, message = "Description must be btween 20 and 270 characters long")
    String description,

    @NotBlank(message = "Price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than 0")
    double price
) {
}