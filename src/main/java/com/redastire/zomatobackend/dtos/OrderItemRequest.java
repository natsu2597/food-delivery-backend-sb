package com.redastire.zomatobackend.dtos;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderItemRequest {
    @NotNull
    private Long menuId;

    @Min(1)
    private int quantity;
}
