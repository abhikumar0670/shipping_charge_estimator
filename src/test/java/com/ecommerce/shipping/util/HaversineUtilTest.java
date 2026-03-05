package com.ecommerce.shipping.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link HaversineUtil}.
 */
class HaversineUtilTest {

    @Test
    void testDistanceBetweenSamePointIsZero() {
        double distance = HaversineUtil.calculateDistance(28.7041, 77.1025, 28.7041, 77.1025);
        assertEquals(0.0, distance, 0.001);
    }

    @Test
    void testDistanceDelhiToMumbai() {
        // Delhi (28.7041, 77.1025) to Mumbai (19.0760, 72.8777) ≈ 1,148 km
        double distance = HaversineUtil.calculateDistance(28.7041, 77.1025, 19.0760, 72.8777);
        assertTrue(distance > 1100 && distance < 1200,
                "Distance Delhi-Mumbai should be ~1148 km but was " + distance);
    }

    @Test
    void testDistanceDelhiToJaipur() {
        // Delhi (28.7041, 77.1025) to Jaipur (26.9124, 75.7873) ≈ 237 km
        double distance = HaversineUtil.calculateDistance(28.7041, 77.1025, 26.9124, 75.7873);
        assertTrue(distance > 220 && distance < 260,
                "Distance Delhi-Jaipur should be ~237 km but was " + distance);
    }

    @Test
    void testDistanceIsSymmetric() {
        double d1 = HaversineUtil.calculateDistance(28.7041, 77.1025, 19.0760, 72.8777);
        double d2 = HaversineUtil.calculateDistance(19.0760, 72.8777, 28.7041, 77.1025);
        assertEquals(d1, d2, 0.001, "Haversine distance should be symmetric");
    }

    @Test
    void testDistanceIsNonNegative() {
        double distance = HaversineUtil.calculateDistance(0, 0, 0, 180);
        assertTrue(distance >= 0, "Distance should be non-negative");
    }

    @Test
    void testShortDistance() {
        // Two nearby points (less than 100 km)
        double distance = HaversineUtil.calculateDistance(28.7041, 77.1025, 28.4595, 77.0266);
        assertTrue(distance < 100, "Short distance should be under 100 km but was " + distance);
    }
}
