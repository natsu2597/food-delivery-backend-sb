package com.redastire.zomatobackend.repository;

import com.redastire.zomatobackend.models.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {
    Optional<Menu> findById(Long id);

    List<Menu> findByNameContainingIgnoreCase(String name);

    List<Menu> findByRestaurantId(Long restaurantId);

    List<Menu> findByCategoryId(Long categoryId);

    List<Menu> findByFoodTypeName(String foodType);

    List<Menu> findByAvailableTrue();
}
