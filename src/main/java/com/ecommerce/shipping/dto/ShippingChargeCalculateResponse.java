package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for the combined shipping charge calculation API.
 * Returns shipping charge + nearest warehouse info.
 *
 * Sample response:
 * {
 *   "shippingCharge": 180.00,
 *   "nearestWarehouse": { ... }
 * }
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ShippingChargeCalculateResponse {
    private Double shippingCharge;
    private String transportMode;
    private String deliverySpeed;
    private Double distanceKm;
    private NearestWarehouseResponse nearestWarehouse;
}
