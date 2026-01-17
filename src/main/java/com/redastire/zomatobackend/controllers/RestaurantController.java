package com.redastire.zomatobackend.controllers;


import com.redastire.zomatobackend.dtos.RestaurantRequest;
import com.redastire.zomatobackend.dtos.RestaurantResponse;
import com.redastire.zomatobackend.models.City;
import com.redastire.zomatobackend.services.RestaurantService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurant")
@AllArgsConstructor
public class RestaurantController {
    private RestaurantService restaurantService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<RestaurantResponse> createRestaurant(@RequestBody @Valid RestaurantRequest restaurant) {
        return ResponseEntity.ok(restaurantService.createRestaurant(restaurant));
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<RestaurantResponse>> fetchByCity(@PathVariable String city) {
        return ResponseEntity.ok(restaurantService.getRestaurantsByCity(city));
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<List<RestaurantResponse>> fetchByName(@PathVariable String name) {
        return ResponseEntity.ok(restaurantService.getRestaurantsByName(name));
    }
}
