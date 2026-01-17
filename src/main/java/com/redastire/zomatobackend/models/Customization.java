package com.redastire.zomatobackend.models;

import jakarta.persistence.*;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Entity
@Data
@Table(name = "customization")
public class Customization {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private Double extraPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CustomisationType customisationType;

    @ManyToMany(mappedBy = "customizations")
    private Set<Menu> menus = new HashSet<>();
}
