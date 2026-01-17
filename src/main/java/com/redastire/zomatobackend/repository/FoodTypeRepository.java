package com.redastire.zomatobackend.repository;

import com.redastire.zomatobackend.models.FoodType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FoodTypeRepository extends JpaRepository<FoodType, Integer> {
    FoodType findById(Long id);
    Optional<FoodType> findByNameIgnoreCase(String name);
    boolean existsByNameIgnoreCase(String name);
}
