package com.ecommerce.shipping.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link LocationDto}.
 */
class LocationDtoTest {

    @Test
    void testBuilder() {
        // Arrange & Act
        LocationDto location = LocationDto.builder()
                .lat(28.6139)
                .lng(77.2090)
                .build();

        // Assert
        assertNotNull(location);
        assertEquals(28.6139, location.getLat());
        assertEquals(77.2090, location.getLng());
    }

    @Test
    void testNoArgsConstructor() {
        // Act
        LocationDto location = new LocationDto();

        // Assert
        assertNotNull(location);
        assertNull(location.getLat());
        assertNull(location.getLng());
    }

    @Test
    void testAllArgsConstructor() {
        // Act
        LocationDto location = new LocationDto(28.6139, 77.2090);

        // Assert
        assertNotNull(location);
        assertEquals(28.6139, location.getLat());
        assertEquals(77.2090, location.getLng());
    }

    @Test
    void testSettersAndGetters() {
        // Arrange
        LocationDto location = new LocationDto();

        // Act
        location.setLat(19.0760);
        location.setLng(72.8777);

        // Assert
        assertEquals(19.0760, location.getLat());
        assertEquals(72.8777, location.getLng());
    }

    @Test
    void testBuilderWithNullValues() {
        // Arrange & Act
        LocationDto location = LocationDto.builder().build();

        // Assert
        assertNotNull(location);
        assertNull(location.getLat());
        assertNull(location.getLng());
    }

    @Test
    void testSetNullValues() {
        // Arrange
        LocationDto location = new LocationDto(28.6139, 77.2090);

        // Act
        location.setLat(null);
        location.setLng(null);

        // Assert
        assertNull(location.getLat());
        assertNull(location.getLng());
    }

    @Test
    void testBoundaryLatitudeValues() {
        // Arrange & Act
        LocationDto location1 = LocationDto.builder().lat(90.0).lng(0.0).build();
        LocationDto location2 = LocationDto.builder().lat(-90.0).lng(0.0).build();

        // Assert
        assertEquals(90.0, location1.getLat());
        assertEquals(-90.0, location2.getLat());
    }

    @Test
    void testBoundaryLongitudeValues() {
        // Arrange & Act
        LocationDto location1 = LocationDto.builder().lat(0.0).lng(180.0).build();
        LocationDto location2 = LocationDto.builder().lat(0.0).lng(-180.0).build();

        // Assert
        assertEquals(180.0, location1.getLng());
        assertEquals(-180.0, location2.getLng());
    }

    @Test
    void testEquatorLocation() {
        // Arrange & Act
        LocationDto location = LocationDto.builder()
                .lat(0.0)
                .lng(0.0)
                .build();

        // Assert
        assertEquals(0.0, location.getLat());
        assertEquals(0.0, location.getLng());
    }

    @Test
    void testPrecisionDoubleValues() {
        // Arrange
        double preciseLat = 28.613915;
        double preciseLng = 77.209021;

        // Act
        LocationDto location = LocationDto.builder()
                .lat(preciseLat)
                .lng(preciseLng)
                .build();

        // Assert
        assertEquals(preciseLat, location.getLat());
        assertEquals(preciseLng, location.getLng());
    }

    @Test
    void testBuilderPartialData() {
        // Arrange & Act
        LocationDto location1 = LocationDto.builder().lat(28.6139).build();
        LocationDto location2 = LocationDto.builder().lng(77.2090).build();

        // Assert
        assertEquals(28.6139, location1.getLat());
        assertNull(location1.getLng(), "Lng should be null when not set");

        assertNull(location2.getLat(), "Lat should be null when not set");
        assertEquals(77.2090, location2.getLng());
    }

    @Test
    void testMutability() {
        // Arrange
        LocationDto location = new LocationDto(10.0, 20.0);

        // Act
        location.setLat(30.0);
        location.setLng(40.0);

        // Assert
        assertEquals(30.0, location.getLat(), "Lat should be mutable");
        assertEquals(40.0, location.getLng(), "Lng should be mutable");
    }

    @Test
    void testNegativeCoordinates() {
        // Arrange & Act - Southern and Western hemispheres
        LocationDto location = LocationDto.builder()
                .lat(-33.8688)  // Sydney latitude
                .lng(-58.3816)  // Buenos Aires longitude (mixed for testing)
                .build();

        // Assert
        assertEquals(-33.8688, location.getLat());
        assertEquals(-58.3816, location.getLng());
    }

    @Test
    void testVerySmallDoubleValues() {
        // Arrange
        double smallLat = 0.000001;
        double smallLng = 0.000002;

        // Act
        LocationDto location = new LocationDto(smallLat, smallLng);

        // Assert
        assertEquals(smallLat, location.getLat());
        assertEquals(smallLng, location.getLng());
    }
}
