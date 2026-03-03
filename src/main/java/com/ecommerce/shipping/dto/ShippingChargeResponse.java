package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for individual shipping charge calculation.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingChargeResponse {

    private Double shippingCharge;
    private String transportMode;
    private String deliverySpeed;
    private Double distanceKm;
}
