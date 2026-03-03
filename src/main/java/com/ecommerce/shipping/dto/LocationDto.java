package com.ecommerce.shipping.dto;

import lombok.*;

/**
 * DTO representing a geographic location with latitude and longitude.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LocationDto {

    private Double lat;
    private Double lng;
}
