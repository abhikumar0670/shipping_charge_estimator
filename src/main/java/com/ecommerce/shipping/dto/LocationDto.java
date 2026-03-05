package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * DTO representing a geographic location.
 */
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class LocationDto {
    private Double latitude;
    private Double longitude;
}
