package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * Response DTO for the nearest warehouse API.
 * Contains warehouse identification and location details.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NearestWarehouseResponse {

    private Long warehouseId;
    private String warehouseName;
    private LocationDto warehouseLocation;
    private Double distanceFromSellerKm;
}
