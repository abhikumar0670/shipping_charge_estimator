package com.ecommerce.shipping.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Represents a Seller in the B2B marketplace.
 * <p>
 * Sellers list products on the marketplace and drop them at the nearest warehouse
 * for delivery to customers (Kirana stores).
 * </p>
 */
@Entity
@Table(name = "sellers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Seller name is required")
    @Size(max = 100, message = "Seller name must not exceed 100 characters")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Contact email is required")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String contactEmail;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid Indian phone number")
    @Column(nullable = false)
    private String phoneNumber;

    @NotBlank(message = "Business registration number is required")
    @Column(nullable = false, unique = true)
    private String registrationNumber;

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be between -90 and 90")
    @DecimalMax(value = "90.0", message = "Latitude must be between -90 and 90")
    @Column(nullable = false)
    private Double latitude;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be between -180 and 180")
    @DecimalMax(value = "180.0", message = "Longitude must be between -180 and 180")
    @Column(nullable = false)
    private Double longitude;
}
