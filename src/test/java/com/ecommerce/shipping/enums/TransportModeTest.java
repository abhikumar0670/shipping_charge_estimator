package com.ecommerce.shipping.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link TransportMode}.
 */
class TransportModeTest {

    @Test
    void testMiniVanForShortDistance() {
        TransportMode mode = TransportMode.fromDistance(50.0);
        assertEquals(TransportMode.MINI_VAN, mode);
        assertEquals(3.0, mode.getRatePerKmPerKg());
    }

    @Test
    void testMiniVanAtZeroDistance() {
        TransportMode mode = TransportMode.fromDistance(0.0);
        assertEquals(TransportMode.MINI_VAN, mode);
    }

    @Test
    void testTruckForMediumDistance() {
        TransportMode mode = TransportMode.fromDistance(250.0);
        assertEquals(TransportMode.TRUCK, mode);
        assertEquals(2.0, mode.getRatePerKmPerKg());
    }

    @Test
    void testTruckAtBoundary100() {
        TransportMode mode = TransportMode.fromDistance(100.0);
        assertEquals(TransportMode.TRUCK, mode);
    }

    @Test
    void testAeroplaneForLongDistance() {
        TransportMode mode = TransportMode.fromDistance(600.0);
        assertEquals(TransportMode.AEROPLANE, mode);
        assertEquals(1.0, mode.getRatePerKmPerKg());
    }

    @Test
    void testAeroplaneAtBoundary500() {
        TransportMode mode = TransportMode.fromDistance(500.0);
        assertEquals(TransportMode.AEROPLANE, mode);
    }

    @Test
    void testNegativeDistanceThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> TransportMode.fromDistance(-1.0));
    }

    @Test
    void testDisplayNames() {
        assertEquals("Mini Van", TransportMode.MINI_VAN.getDisplayName());
        assertEquals("Truck", TransportMode.TRUCK.getDisplayName());
        assertEquals("Aeroplane", TransportMode.AEROPLANE.getDisplayName());
    }
}
