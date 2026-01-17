package com.redastire.zomatobackend.controllers;


import com.redastire.zomatobackend.dtos.OrderRequest;
import com.redastire.zomatobackend.dtos.OrderResponse;
import com.redastire.zomatobackend.services.OrderService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
@AllArgsConstructor
public class OrderController {
    private OrderService orderService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<OrderResponse> createOrder(@RequestBody @Valid OrderRequest orderRequest) {
        return ResponseEntity.ok(orderService.createOrder(orderRequest));
    }

    @GetMapping("/fetchByResId/{restaurantId}")
    public ResponseEntity<List<OrderResponse>> getOrderByRestaurantId(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(orderService.getOrdersByRestaurants(restaurantId));
    }

    @GetMapping("/fetchByUser")
    public ResponseEntity<List<OrderResponse>> getOrderByUserId() {
        return ResponseEntity.ok(orderService.getOrdersByCurrentUser());
    }
}
