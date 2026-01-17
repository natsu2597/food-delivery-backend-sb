package com.redastire.zomatobackend.dtos;

import com.redastire.zomatobackend.models.CustomisationType;
import lombok.Data;

@Data
public class CustomizationRequest {
    private Long customizationId;
    private String name;
    private Double price;
    private Integer quantity;
    private CustomisationType customisationType;
}
