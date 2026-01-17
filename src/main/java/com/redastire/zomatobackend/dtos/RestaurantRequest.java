package com.redastire.zomatobackend.dtos;

import com.redastire.zomatobackend.models.City;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RestaurantRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Description is required is required")
    @Size(max = 200, message = "Description cannot be over 200 characters")
    private String description;

    @NotNull(message = "City is required")
    private City city;
}
