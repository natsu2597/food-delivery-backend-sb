package com.redastire.zomatobackend.dtos;


import com.redastire.zomatobackend.models.CustomisationType;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomizationResponse {
    private Long customizationId;
    private String name;
    private Double extraPrice;
    private CustomisationType type;

}
