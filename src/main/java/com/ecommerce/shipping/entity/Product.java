package com.ecommerce.shipping.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Represents a Product listed by a Seller on the marketplace.
 * <p>
 * Products have physical attributes (weight, dimensions) that affect
 * shipping charge calculations.
 * </p>
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Size(max = 150, message = "Product name must not exceed 150 characters")
    @Column(nullable = false)
    private String name;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    @Column(nullable = false)
    private Double price;

    @NotNull(message = "Weight is required")
    @Positive(message = "Weight must be positive")
    @Column(nullable = false)
    private Double weightInKg;

    @NotNull(message = "Length is required")
    @Positive(message = "Length must be positive")
    @Column(nullable = false)
    private Double length; // in cm

    @NotNull(message = "Width is required")
    @Positive(message = "Width must be positive")
    @Column(nullable = false)
    private Double width; // in cm

    @NotNull(message = "Height is required")
    @Positive(message = "Height must be positive")
    @Column(nullable = false)
    private Double height; // in cm

    @NotNull(message = "Seller ID is required")
    @Column(name = "seller_id", nullable = false)
    private Long sellerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", insertable = false, updatable = false)
    @ToString.Exclude
    private Seller seller;

    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;

    @Column(nullable = false)
    @Builder.Default
    private Boolean active = true;
}
