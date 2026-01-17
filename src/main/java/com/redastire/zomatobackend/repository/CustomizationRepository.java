package com.redastire.zomatobackend.repository;

import com.redastire.zomatobackend.models.Customization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface CustomizationRepository extends JpaRepository<Customization, Integer> {
    Customization findByName(String name);
    boolean existsByNameIgnoreCase(String name);
}
