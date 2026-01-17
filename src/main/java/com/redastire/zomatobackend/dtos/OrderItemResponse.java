package com.redastire.zomatobackend.dtos;


import lombok.Data;

@Data
public class OrderItemResponse {
    private Long id;
    private Long menuId;
    private String menuName;
    private Integer quantity;
    private Double priceAtOrder;
}
