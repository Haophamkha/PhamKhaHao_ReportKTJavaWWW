package com.example.phamkhahao_22674001_onck.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    @Min(1)
    private double price;

    @Min(0)
    private int quantity;

    private String description;
    private String imageUrl;

    @NotNull(message = "Category bắt buộc chọn")
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
