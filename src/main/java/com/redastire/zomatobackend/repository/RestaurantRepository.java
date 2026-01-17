package com.redastire.zomatobackend.repository;

import com.redastire.zomatobackend.models.City;
import com.redastire.zomatobackend.models.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
    Restaurant findById(Long id);
    List<Restaurant> findByNameContainingIgnoreCase(String name);
    List<Restaurant> findByCity(City city);
    boolean existsByNameIgnoreCase(String name);
}
