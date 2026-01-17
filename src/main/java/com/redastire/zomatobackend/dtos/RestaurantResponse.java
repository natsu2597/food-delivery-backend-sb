package com.redastire.zomatobackend.dtos;

import com.redastire.zomatobackend.models.City;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class RestaurantResponse {
    private Long id;
    private String name;
    private String address;
    private String description;
    private String city;


}
