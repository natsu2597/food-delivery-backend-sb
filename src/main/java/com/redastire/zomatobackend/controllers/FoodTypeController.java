package com.redastire.zomatobackend.controllers;


import com.redastire.zomatobackend.dtos.FoodTypeRequest;
import com.redastire.zomatobackend.dtos.FoodTypeResponse;
import com.redastire.zomatobackend.services.CustomizationService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foodType")
@AllArgsConstructor
public class FoodTypeController {
    private final CustomizationService foodTypeService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<FoodTypeResponse> createFoodType(@RequestBody FoodTypeRequest foodTypeRequest) {
        return ResponseEntity.ok(foodTypeService.createFoodType(foodTypeRequest));
    }

    @GetMapping("/getByName")
    public ResponseEntity<FoodTypeResponse> getFoodTypeByName(@RequestBody FoodTypeRequest foodTypeRequest) {
        return ResponseEntity.ok(foodTypeService.findFoodTypeByName(foodTypeRequest.getName()));
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<FoodTypeResponse>> fetchAllFoodType() {
        return ResponseEntity.ok(foodTypeService.getAllFoodTypes());
    }
}
