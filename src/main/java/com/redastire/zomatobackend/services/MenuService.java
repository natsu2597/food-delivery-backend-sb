package com.redastire.zomatobackend.services;

import com.redastire.zomatobackend.dtos.MenuRequest;
import com.redastire.zomatobackend.dtos.MenuResponse;
import com.redastire.zomatobackend.models.Category;
import com.redastire.zomatobackend.models.FoodType;
import com.redastire.zomatobackend.models.Menu;
import com.redastire.zomatobackend.models.Restaurant;
import com.redastire.zomatobackend.repository.CategoryRepository;
import com.redastire.zomatobackend.repository.FoodTypeRepository;
import com.redastire.zomatobackend.repository.MenuRepository;
import com.redastire.zomatobackend.repository.RestaurantRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MenuService {
    private final MenuRepository menuRepository;
    private final ImageUploadService imageUploadService;
    private final RestaurantRepository restaurantRepository;
    private final CategoryRepository categoryRepository;
    private final FoodTypeRepository foodTypeRepository;

    @Transactional
    public MenuResponse createMenu(MenuRequest menuRequest) {
        Menu menuResponse = new Menu();
        List<String> imageUrls = imageUploadService.uploadImages(menuRequest.getImageUrl()).stream().toList();
        Restaurant restaurant = restaurantRepository.findById(menuRequest.getRestaurantId());
        Category category = categoryRepository.findById(menuRequest.getCategoryId());
        FoodType type = foodTypeRepository.findById(menuRequest.getFoodTypeId());

        menuResponse.setName(menuRequest.getName());
        menuResponse.setDescription(menuRequest.getDescription());
        menuResponse.setPrice(menuRequest.getPrice());
        menuResponse.setImageUrl(imageUrls);
        menuResponse.setAvailable(true);
        menuResponse.setRestaurant(restaurant);
        menuResponse.setCategory(category);
        menuResponse.setFoodType(type);

        Menu saved = menuRepository.save(menuResponse);

        return new MenuResponse(saved.getId(),saved.getName(),saved.getDescription(),saved.getPrice(),saved.getImageUrl(),saved.isAvailable(),saved.getRestaurant().getId().toString(),saved.getCategory().getId().toString(),saved.getFoodType().getId().toString());
    }

    public List<MenuResponse> getMenuByName(String name){
        return menuRepository.findByNameContainingIgnoreCase(name)
                .stream()
                .map(menu -> new MenuResponse(menu.getId(),menu.getName(),menu.getDescription(),menu.getPrice(),menu.getImageUrl(),menu.isAvailable(),menu.getRestaurant().toString(),menu.getCategory().toString(),menu.getFoodType().toString())).toList();
    }

    public List<MenuResponse> getMenuByRestaurantId(Long restaurantId){
        return menuRepository.findByRestaurantId(restaurantId)
                .stream()
                .map(menu -> new MenuResponse(menu.getId(),menu.getName(),menu.getDescription(),menu.getPrice(),menu.getImageUrl(),menu.isAvailable(),menu.getRestaurant().toString(),menu.getCategory().toString(),menu.getFoodType().toString())).toList();

    }

}
