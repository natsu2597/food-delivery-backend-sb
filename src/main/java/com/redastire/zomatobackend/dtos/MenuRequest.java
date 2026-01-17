package com.redastire.zomatobackend.dtos;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Data
public class MenuRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotNull(message = "Price is required")
    @DecimalMin(value = "10.0", message = "Price must be at least 10.00 Rs.")
    private BigDecimal price;

    @NotBlank(message = "Description is required")
    private String description;


    private List<MultipartFile> imageUrl;
    @NotNull(message = "Category is required")
    private Long categoryId;
    @NotNull(message = "FoodType is required")
    private Long foodTypeId;
    @NotNull(message = "Restaurant is required")
    private Long restaurantId;
}
