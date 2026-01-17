package com.redastire.zomatobackend.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FoodTypeRequest {
    @NotBlank(message = "Name is required")
    @Size(max = 20, message = "Name cannot be more than 20 characters")
    private String name;
}
