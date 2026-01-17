package com.redastire.zomatobackend.services;


import com.redastire.zomatobackend.dtos.CategoryRequest;
import com.redastire.zomatobackend.dtos.CategoryResponse;
import com.redastire.zomatobackend.models.Category;
import com.redastire.zomatobackend.repository.CategoryRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryResponse createCategory(CategoryRequest categoryRequest) {
        if(categoryRepository.existsByNameIgnoreCase(categoryRequest.getName())) {
            throw new RuntimeException("Category with name " + categoryRequest.getName() + " already exists");
        }
        Category category = new Category();
        category.setName(categoryRequest.getName());

        Category saved = categoryRepository.save(category);
        return new CategoryResponse(saved.getId(), saved.getName());
    }


    public List<CategoryResponse> getAllCategories(){
        return categoryRepository.findAll()
                .stream()
                .map(cat -> new CategoryResponse(cat.getId(), cat.getName()))
                .toList();
    }
}
