package com.redastire.zomatobackend.dtos;



import com.redastire.zomatobackend.models.OrderStatus;
import com.redastire.zomatobackend.models.Restaurant;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderResponse {
    private Long id;
    private Restaurant restaurant;
    private List<OrderItemResponse> orderItems;
    private OrderStatus orderStatus;
    private String username;
    private Double totalAmount;
    private LocalDateTime createdAt;

}
