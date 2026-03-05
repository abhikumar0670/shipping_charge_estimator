package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for shipping charge calculation (warehouse → customer).
 *
 * Sample response:
 * {
 *   "shippingCharge": 150.00,
 *   "transportMode": "Truck",
 *   "deliverySpeed": "Standard",
 *   "distanceKm": 250.5
 * }
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ShippingChargeResponse {
    private Double shippingCharge;
    private String transportMode;
    private String deliverySpeed;
    private Double distanceKm;
}
