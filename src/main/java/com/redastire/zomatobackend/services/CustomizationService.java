package com.redastire.zomatobackend.services;

import com.redastire.zomatobackend.dtos.*;
import com.redastire.zomatobackend.models.Customization;
import com.redastire.zomatobackend.models.FoodType;
import com.redastire.zomatobackend.repository.CustomizationRepository;
import com.redastire.zomatobackend.repository.FoodTypeRepository;
import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomizationService {
    private final CustomizationRepository  customizationRepository;
    private final FoodTypeRepository foodTypeRepository;

    public CustomizationResponse createCustomization(CustomizationRequest customizationRequest) {
        if(customizationRepository.existsByNameIgnoreCase(customizationRequest.getName())){
            throw new EntityExistsException("Customization with name " + customizationRequest.getName() + " already exists");
        }
        Customization customization = new Customization();
        customization.setName(customizationRequest.getName());
        customization.setExtraPrice(customizationRequest.getPrice());
        customization.setCustomisationType(customizationRequest.getCustomisationType());
        Customization saved = customizationRepository.save(customization);
        return new CustomizationResponse(saved.getId(),saved.getName(),saved.getExtraPrice(),saved.getCustomisationType());
    }

    public CustomizationResponse findCustomizationByName(String name){
        Customization customization = customizationRepository.findByName(name);
        return new CustomizationResponse(customization.getId(), customization.getName(), customization.getExtraPrice(), customization.getCustomisationType());
    }

    public List<CustomizationResponse> getAllCustomizations(){
        return customizationRepository.findAll()
                .stream()
                .map(cust -> new CustomizationResponse(cust.getId(), cust.getName(), cust.getExtraPrice(), cust.getCustomisationType())).toList();
    }

    public FoodTypeResponse createFoodType(FoodTypeRequest foodTypeRequest) {
        if(foodTypeRepository.existsByNameIgnoreCase(foodTypeRequest.getName())){
            throw new EntityExistsException("Food type with name " + foodTypeRequest.getName() + " already exists");
        }

        FoodType foodType = new FoodType();
        foodType.setName(foodTypeRequest.getName());
        FoodType saved = foodTypeRepository.save(foodType);
        return new FoodTypeResponse(saved.getId(),saved.getName());
    }

    public FoodTypeResponse findFoodTypeByName(String name){
        FoodType foodType = foodTypeRepository.findByNameIgnoreCase(name)
                .orElseThrow(() ->
                        new EntityNotFoundException("FoodType not found " + name));
        return new FoodTypeResponse(foodType.getId(),foodType.getName());
    }

    public List<FoodTypeResponse> getAllFoodTypes(){
        return foodTypeRepository.findAll()
                .stream()
                .map(type -> new FoodTypeResponse(type.getId(),type.getName())).toList();
    }
}
