package com.ecommerce.shipping.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link HaversineUtil}.
 * Tests the Haversine formula implementation for calculating distances between geographic coordinates.
 */
class HaversineUtilTest {

    private static final double DELTA = 0.1; // Tolerance for distance comparisons in km

    @Test
    void testConstructorThrowsException() {
        // Test that utility class cannot be instantiated
        assertThrows(java.lang.reflect.InvocationTargetException.class, () -> {
            java.lang.reflect.Constructor<HaversineUtil> constructor = HaversineUtil.class.getDeclaredConstructor();
            constructor.setAccessible(true);
            constructor.newInstance();
        });
    }

    @Test
    void testCalculateDistance_SamePoint() {
        // Arrange: Same coordinates
        double lat = 28.6139; // Delhi
        double lon = 77.2090;

        // Act
        double distance = HaversineUtil.calculateDistance(lat, lon, lat, lon);

        // Assert: Distance should be zero
        assertEquals(0.0, distance, 0.001, "Distance between same point should be zero");
    }

    @Test
    void testCalculateDistance_DelhiToMumbai() {
        // Arrange: Delhi to Mumbai (approximately 1150 km)
        double delhiLat = 28.6139;
        double delhiLon = 77.2090;
        double mumbaiLat = 19.0760;
        double mumbaiLon = 72.8777;

        // Act
        double distance = HaversineUtil.calculateDistance(delhiLat, delhiLon, mumbaiLat, mumbaiLon);

        // Assert: Distance should be approximately 1150 km
        assertEquals(1150, distance, 5, "Distance from Delhi to Mumbai should be approx 1150 km");
    }

    @Test
    void testCalculateDistance_BangaloreToChennai() {
        // Arrange: Bangalore to Chennai (approximately 290 km)
        double bangaloreLat = 12.971599;
        double bangaloreLon = 77.594566;
        double chennaiLat = 13.0827;
        double chennaiLon = 80.2707;

        // Act
        double distance = HaversineUtil.calculateDistance(bangaloreLat, bangaloreLon, chennaiLat, chennaiLon);

        // Assert: Distance should be approximately 290 km
        assertEquals(290, distance, 1, "Distance from Bangalore to Chennai should be approx 290 km");
    }

    @Test
    void testCalculateDistance_EquatorPoints() {
        // Arrange: Two points on the equator
        double lat1 = 0.0;
        double lon1 = 0.0;
        double lat2 = 0.0;
        double lon2 = 10.0;

        // Act
        double distance = HaversineUtil.calculateDistance(lat1, lon1, lat2, lon2);

        // Assert: Distance should be approximately 1113 km (10 degrees at equator)
        assertEquals(1113, distance, 10, "Distance between equator points should be calculated correctly");
    }

    @Test
    void testCalculateDistance_Symmetry() {
        // Arrange: Delhi and Mumbai coordinates
        double delhiLat = 28.6139;
        double delhiLon = 77.2090;
        double mumbaiLat = 19.0760;
        double mumbaiLon = 72.8777;

        // Act
        double distance1 = HaversineUtil.calculateDistance(delhiLat, delhiLon, mumbaiLat, mumbaiLon);
        double distance2 = HaversineUtil.calculateDistance(mumbaiLat, mumbaiLon, delhiLat, delhiLon);

        // Assert: Distance should be same regardless of order
        assertEquals(distance1, distance2, 0.001, "Distance calculation should be symmetric");
    }

    @ParameterizedTest
    @CsvSource({
            "-91.0, 0.0, 0.0, 0.0",    // Invalid latitude < -90
            "91.0, 0.0, 0.0, 0.0",     // Invalid latitude > 90
            "0.0, -181.0, 0.0, 0.0",   // Invalid longitude < -180
            "0.0, 181.0, 0.0, 0.0"     // Invalid longitude > 180
    })
    void testCalculateDistance_InvalidFirstCoordinates(double lat1, double lon1, double lat2, double lon2) {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> HaversineUtil.calculateDistance(lat1, lon1, lat2, lon2),
                "Should throw exception for invalid first coordinates");
    }

    @ParameterizedTest
    @CsvSource({
            "0.0, 0.0, -91.0, 0.0",    // Invalid latitude < -90
            "0.0, 0.0, 91.0, 0.0",     // Invalid latitude > 90
            "0.0, 0.0, 0.0, -181.0",   // Invalid longitude < -180
            "0.0, 0.0, 0.0, 181.0"     // Invalid longitude > 180
    })
    void testCalculateDistance_InvalidSecondCoordinates(double lat1, double lon1, double lat2, double lon2) {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> HaversineUtil.calculateDistance(lat1, lon1, lat2, lon2),
                "Should throw exception for invalid second coordinates");
    }

    @Test
    void testCalculateDistance_BoundaryLatitudes() {
        // Arrange: Valid boundary latitudes
        double northPole = 90.0;
        double southPole = -90.0;
        double lon = 0.0;

        // Act
        double distance = HaversineUtil.calculateDistance(northPole, lon, southPole, lon);

        // Assert: Distance from North Pole to South Pole should be approximately 20015 km (half Earth's circumference)
        assertEquals(20015, distance, 50, "Distance from North to South Pole should be half Earth's circumference");
    }

    @Test
    void testCalculateDistance_BoundaryLongitudes() {
        // Arrange: Valid boundary longitudes
        double lat = 0.0;
        double westmost = -180.0;
        double eastmost = 180.0;

        // Act
        double distance = HaversineUtil.calculateDistance(lat, westmost, lat, eastmost);

        // Assert: Distance should be zero (same point on opposite sides of date line)
        assertEquals(0.0, distance, 0.001, "Longitude -180 and 180 represent the same meridian");
    }

    @Test
    void testCalculateDistance_ShortDistance() {
        // Arrange: Two nearby points (1 km apart approximately)
        double lat1 = 28.60;
        double lon1 = 77.20;
        double lat2 = 28.61; // Approximately 1 km north
        double lon2 = 77.20;

        // Act
        double distance = HaversineUtil.calculateDistance(lat1, lon1, lat2, lon2);

        // Assert: Distance should be approximately 1 km
        assertTrue(distance > 0.5 && distance < 2.0, "Distance should be approximately 1 km");
    }

    @Test
    void testCalculateDistance_LongDistance() {
        // Arrange: New York to Tokyo (approximately 10850 km)
        double nyLat = 40.7128;
        double nyLon = -74.0060;
        double tokyoLat = 35.6762;
        double tokyoLon = 139.6503;

        // Act
        double distance = HaversineUtil.calculateDistance(nyLat, nyLon, tokyoLat, tokyoLon);

        // Assert: Distance should be approximately 10850 km
        assertEquals(10850, distance, 100, "Distance from New York to Tokyo should be approx 10850 km");
    }

    @Test
    void testCalculateDistance_NegativeCoordinates() {
        // Arrange: Points with negative coordinates (southern and western hemispheres)
        double lat1 = -33.8688; // Sydney
        double lon1 = 151.2093;
        double lat2 = -34.6037; // Buenos Aires
        double lon2 = -58.3816;

        // Act
        double distance = HaversineUtil.calculateDistance(lat1, lon1, lat2, lon2);

        // Assert: Distance should be positive and reasonable
        assertTrue(distance > 11000, "Distance between Sydney and Buenos Aires should be over 11000 km");
    }

    @Test
    void testCalculateDistance_PrecisionAtEquator() {
        // Arrange: Points 1 degree apart at equator
        double lat = 0.0;
        double lon1 = 0.0;
        double lon2 = 1.0;

        // Act
        double distance = HaversineUtil.calculateDistance(lat, lon1, lat, lon2);

        // Assert: 1 degree at equator is approximately 111.32 km
        assertEquals(111.32, distance, 1.0, "1 degree at equator should be approximately 111.32 km");
    }
}
