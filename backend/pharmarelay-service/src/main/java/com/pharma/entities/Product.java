package com.pharma.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseEntity {

    @Column(nullable = false)
    private String productName;

    @Column(nullable = false)
    private String manufacturer;

    private String genericName;

    private String category;

    private String strength;

    private String description;
}