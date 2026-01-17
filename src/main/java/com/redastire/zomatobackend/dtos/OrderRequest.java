package com.redastire.zomatobackend.dtos;


import com.redastire.zomatobackend.models.OrderItem;
import com.redastire.zomatobackend.models.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {


    @NotNull(message = "Restaurant is required")
    private Long restaurantId;

    @NotNull(message = "Order cannot is required")
    private List<OrderItemRequest> orderItems;

    private double totalAmount;
}
