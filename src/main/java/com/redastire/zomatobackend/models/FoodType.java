package com.redastire.zomatobackend.models;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "food_types")
public class FoodType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String name;
}
