package com.ecommerce.shipping.dto;

import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Request DTO for the combined shipping charge calculation API.
 *
 * Sample request:
 * {
 *   "sellerId": 1,
 *   "customerId": 2,
 *   "deliverySpeed": "express"
 * }
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ShippingChargeCalculateRequest {

    @NotNull(message = "Seller ID is required")
    @Positive(message = "Seller ID must be a positive number")
    private Long sellerId;

    @NotNull(message = "Customer ID is required")
    @Positive(message = "Customer ID must be a positive number")
    private Long customerId;

    @NotBlank(message = "Delivery speed is required (standard / express)")
    private String deliverySpeed;
}
