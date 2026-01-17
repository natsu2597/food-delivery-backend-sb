package com.redastire.zomatobackend.controllers;


import com.redastire.zomatobackend.dtos.MenuRequest;
import com.redastire.zomatobackend.dtos.MenuResponse;
import com.redastire.zomatobackend.services.MenuService;
import lombok.AllArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menu")
@AllArgsConstructor
public class MenuController {
    private MenuService menuService;

    @PostMapping(value = "/create",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<MenuResponse> createMenu(@ModelAttribute MenuRequest menu) {
        return ResponseEntity.ok(menuService.createMenu(menu));
    }

    @GetMapping("/fetchByName/{name}")
    public ResponseEntity<List<MenuResponse>> getMenuByName(@PathVariable String name) {
        return ResponseEntity.ok(menuService.getMenuByName(name));
    }

    @GetMapping("/fetchByResId/{id}")
    public ResponseEntity<List<MenuResponse>> getMenuByResId(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.getMenuByRestaurantId(id));
    }
}
