package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for the combined shipping charge calculation API.
 * Includes both the shipping charge and the nearest warehouse details.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShippingChargeCalculateResponse {

    private Double shippingCharge;
    private String transportMode;
    private String deliverySpeed;
    private Double distanceKm;
    private NearestWarehouseResponse nearestWarehouse;
}
