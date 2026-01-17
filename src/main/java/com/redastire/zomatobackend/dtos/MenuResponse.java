package com.redastire.zomatobackend.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class MenuResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private List<String> imageUrl;
    private boolean available;
    private String restaurant;
    private String category;
    private String foodType;
}
