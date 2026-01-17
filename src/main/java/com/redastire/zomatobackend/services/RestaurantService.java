package com.redastire.zomatobackend.services;


import com.redastire.zomatobackend.dtos.RestaurantRequest;
import com.redastire.zomatobackend.dtos.RestaurantResponse;
import com.redastire.zomatobackend.models.City;
import com.redastire.zomatobackend.models.Restaurant;
import com.redastire.zomatobackend.repository.RestaurantRepository;
import jakarta.persistence.EntityExistsException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RestaurantService {
    private final RestaurantRepository restaurantRepository;

    public RestaurantResponse createRestaurant(RestaurantRequest restaurantRequest) {


        Restaurant restaurant = new Restaurant();
        restaurant.setName(restaurantRequest.getName());
        restaurant.setAddress(restaurantRequest.getAddress());
        restaurant.setCity(restaurantRequest.getCity());
        restaurant.setDescription(restaurantRequest.getDescription());

        Restaurant savedRestaurant = restaurantRepository.save(restaurant);
        return new RestaurantResponse(savedRestaurant.getId(),savedRestaurant.getName(),savedRestaurant.getAddress(),savedRestaurant.getDescription(),savedRestaurant.getCity().toString());
    }

    public List<RestaurantResponse> getRestaurantsByCity(String city) {
        City enumCity;
        try{
            enumCity = City.valueOf(city.toUpperCase());
        }

        catch (IllegalArgumentException e){
            throw new RuntimeException("Invalid city" + city);
        }
        return restaurantRepository.findByCity(enumCity)
                .stream()
                .map(res -> new RestaurantResponse(res.getId(),res.getName(),res.getAddress(),res.getDescription(),res.getCity().toString())).toList();
    }

    public List<RestaurantResponse> getRestaurantsByName(String name) {
        return restaurantRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(res -> new RestaurantResponse(res.getId(),res.getName(),res.getAddress(),res.getDescription(),res.getCity().toString())).toList();
    }
}
