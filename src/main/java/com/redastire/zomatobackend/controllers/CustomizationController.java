package com.redastire.zomatobackend.controllers;


import com.redastire.zomatobackend.dtos.CustomizationRequest;
import com.redastire.zomatobackend.dtos.CustomizationResponse;
import com.redastire.zomatobackend.services.CustomizationService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customization")
@AllArgsConstructor
public class CustomizationController {
    private final CustomizationService customizationService;

    @PostMapping("/create")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<CustomizationResponse> createCustomization(@RequestBody @Valid CustomizationRequest request){
        return ResponseEntity.ok(customizationService.createCustomization(request));
    }

    @GetMapping("/fetchByName")
    public ResponseEntity<CustomizationResponse> findCustByName(@RequestBody CustomizationRequest request){
        return ResponseEntity.ok(customizationService.findCustomizationByName(request.getName()));
    }

    @GetMapping("/getAllCustom")
    public ResponseEntity<List<CustomizationResponse>> getAllCustom(){
        return ResponseEntity.ok(customizationService.getAllCustomizations());
    }
}
