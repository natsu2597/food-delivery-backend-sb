package com.redastire.zomatobackend.repository;

import com.redastire.zomatobackend.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category,String> {
    Category findById(Long name);
    boolean existsByNameIgnoreCase(String name);
}
