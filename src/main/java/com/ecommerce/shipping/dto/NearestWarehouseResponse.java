package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for the nearest warehouse API.
 *
 * Sample response:
 * {
 *   "warehouseId": 789,
 *   "warehouseName": "BLR_Warehouse",
 *   "warehouseLocation": { "lat": 12.99999, "lng": 37.923273 },
 *   "distanceFromSellerKm": 15.42
 * }
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class NearestWarehouseResponse {
    private Long warehouseId;
    private String warehouseName;
    private LocationDto warehouseLocation;
    private Double distanceFromSellerKm;
}
