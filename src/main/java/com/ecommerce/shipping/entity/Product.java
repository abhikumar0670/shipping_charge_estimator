package com.ecommerce.shipping.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Represents a Product listed by a Seller on the marketplace.
 *
 * Products have physical attributes (weight, dimensions) that directly
 * affect shipping charge calculations.
 *
 * Fields:
 *   id, name, price, weightInKg, length, width, height, sellerId
 */
@Entity
@Table(name = "products")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Product name is required")
    @Column(nullable = false)
    private String name;

    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    @Column(nullable = false)
    private Double price;

    @NotNull(message = "Weight is required")
    @Positive(message = "Weight must be positive")
    @Column(name = "weight_in_kg", nullable = false)
    private Double weightInKg;

    @NotNull(message = "Length is required")
    @Positive(message = "Length must be positive")
    @Column(nullable = false)
    private Double length;

    @NotNull(message = "Width is required")
    @Positive(message = "Width must be positive")
    @Column(nullable = false)
    private Double width;

    @NotNull(message = "Height is required")
    @Positive(message = "Height must be positive")
    @Column(nullable = false)
    private Double height;

    @NotNull(message = "Seller ID is required")
    @Column(name = "seller_id", nullable = false)
    private Long sellerId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", insertable = false, updatable = false)
    private Seller seller;
}
