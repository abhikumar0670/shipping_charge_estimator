package com.ecommerce.shipping.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link TransportMode} enum.
 */
class TransportModeTest {

    @Test
    void testMiniVanConstants() {
        // Arrange & Act
        TransportMode miniVan = TransportMode.MINI_VAN;

        // Assert
        assertEquals(0, miniVan.getMinDistanceKm(), "MiniVan min distance should be 0");
        assertEquals(100, miniVan.getMaxDistanceKm(), "MiniVan max distance should be 100");
        assertEquals(3.0, miniVan.getRatePerKmPerKg(), "MiniVan rate should be 3.0");
        assertEquals("Mini Van", miniVan.getDisplayName(), "MiniVan display name should be 'Mini Van'");
    }

    @Test
    void testTruckConstants() {
        // Arrange & Act
        TransportMode truck = TransportMode.TRUCK;

        // Assert
        assertEquals(100, truck.getMinDistanceKm(), "Truck min distance should be 100");
        assertEquals(500, truck.getMaxDistanceKm(), "Truck max distance should be 500");
        assertEquals(2.0, truck.getRatePerKmPerKg(), "Truck rate should be 2.0");
        assertEquals("Truck", truck.getDisplayName(), "Truck display name should be 'Truck'");
    }

    @Test
    void testAeroplaneConstants() {
        // Arrange & Act
        TransportMode aeroplane = TransportMode.AEROPLANE;

        // Assert
        assertEquals(500, aeroplane.getMinDistanceKm(), "Aeroplane min distance should be 500");
        assertEquals(Double.MAX_VALUE, aeroplane.getMaxDistanceKm(), "Aeroplane max distance should be MAX_VALUE");
        assertEquals(1.0, aeroplane.getRatePerKmPerKg(), "Aeroplane rate should be 1.0");
        assertEquals("Aeroplane", aeroplane.getDisplayName(), "Aeroplane display name should be 'Aeroplane'");
    }

    @Test
    void testEnumValuesCount() {
        // Arrange & Act
        TransportMode[] values = TransportMode.values();

        // Assert
        assertEquals(3, values.length, "Should have exactly 3 transport modes");
    }

    @Test
    void testEnumValues() {
        // Arrange & Act
        TransportMode[] values = TransportMode.values();

        // Assert
        assertArrayEquals(new TransportMode[]{TransportMode.MINI_VAN, TransportMode.TRUCK, TransportMode.AEROPLANE},
                values, "Enum values should be MINI_VAN,  TRUCK, AEROPLANE in order");
    }

    @Test
    void testFromDistance_ZeroKm() {
        // Act
        TransportMode result = TransportMode.fromDistance(0.0);

        // Assert
        assertEquals(TransportMode.MINI_VAN, result, "0 km should use MINI_VAN");
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.0, 1.0, 50.0, 99.0, 99.9})
    void testFromDistance_MiniVanRange(double distance) {
        // Act
        TransportMode result = TransportMode.fromDistance(distance);

        // Assert
        assertEquals(TransportMode.MINI_VAN, result,
                "Distance " + distance + " km should use MINI_VAN");
    }

    @Test
    void testFromDistance_ExactlyOneHundred() {
        // Act
        TransportMode result = TransportMode.fromDistance(100.0);

        // Assert
        assertEquals(TransportMode.TRUCK, result, "Exactly 100 km should use TRUCK");
    }

    @ParameterizedTest
    @ValueSource(doubles = {100.0, 100.1, 250.0, 499.0, 499.9})
    void testFromDistance_TruckRange(double distance) {
        // Act
        TransportMode result = TransportMode.fromDistance(distance);

        // Assert
        assertEquals(TransportMode.TRUCK, result,
                "Distance " + distance + " km should use TRUCK");
    }

    @Test
    void testFromDistance_ExactlyFiveHundred() {
        // Act
        TransportMode result = TransportMode.fromDistance(500.0);

        // Assert
        assertEquals(TransportMode.AEROPLANE, result,
                "Exactly 500 km should use AEROPLANE (edge case fallback)");
    }

    @ParameterizedTest
    @ValueSource(doubles = {500.0, 500.1, 1000.0, 5000.0, 10000.0})
    void testFromDistance_AeroplaneRange(double distance) {
        // Act
        TransportMode result = TransportMode.fromDistance(distance);

        // Assert
        assertEquals(TransportMode.AEROPLANE, result,
                "Distance " + distance + " km should use AEROPLANE");
    }

    @Test
    void testFromDistance_VeryLargeDistance() {
        // Arrange
        double veryLargeDistance = 50000.0;

        // Act
        TransportMode result = TransportMode.fromDistance(veryLargeDistance);

        // Assert
        assertEquals(TransportMode.AEROPLANE, result,
                "Very large distance should use AEROPLANE");
    }

    @Test
    void testFromDistance_NegativeDistance() {
        // Arrange
        double negativeDistance = -10.0;

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> TransportMode.fromDistance(negativeDistance),
                "Should throw exception for negative distance");
        assertTrue(exception.getMessage().contains("negative"),
                "Exception message should mention negative");
        assertTrue(exception.getMessage().contains(String.valueOf(negativeDistance)),
                "Exception message should include the invalid distance value");
    }

    @ParameterizedTest
    @ValueSource(doubles = {-1.0, -0.1, -100.0, -1000.0})
    void testFromDistance_VariousNegativeDistances(double distance) {
        // Act & Assert
        assertThrows(IllegalArgumentException.class,
                () -> TransportMode.fromDistance(distance),
                "Should throw exception for negative distance: " + distance);
    }

    @Test
    void testFromDistance_BoundaryTransition_MiniVanToTruck() {
        // Arrange
        double justBelow = 99.9;
        double justAt = 100.0;
        double justAbove = 100.1;

        // Act
        TransportMode below = TransportMode.fromDistance(justBelow);
        TransportMode at = TransportMode.fromDistance(justAt);
        TransportMode above = TransportMode.fromDistance(justAbove);

        // Assert
        assertEquals(TransportMode.MINI_VAN, below, "99.9 km should use MINI_VAN");
        assertEquals(TransportMode.TRUCK, at, "100.0 km should use TRUCK");
        assertEquals(TransportMode.TRUCK, above, "100.1 km should use TRUCK");
    }

    @Test
    void testFromDistance_BoundaryTransition_TruckToAeroplane() {
        // Arrange
        double justBelow = 499.9;
        double justAt = 500.0;
        double justAbove = 500.1;

        // Act
        TransportMode below = TransportMode.fromDistance(justBelow);
        TransportMode at = TransportMode.fromDistance(justAt);
        TransportMode above = TransportMode.fromDistance(justAbove);

        // Assert
        assertEquals(TransportMode.TRUCK, below, "499.9 km should use TRUCK");
        assertEquals(TransportMode.AEROPLANE, at, "500.0 km should use AEROPLANE");
        assertEquals(TransportMode.AEROPLANE, above, "500.1 km should use AEROPLANE");
    }

    @ParameterizedTest
    @CsvSource({
            "0.0, MINI_VAN",
            "50.0, MINI_VAN",
            "99.9, MINI_VAN",
            "100.0, TRUCK",
            "250.0, TRUCK",
            "499.9, TRUCK",
            "500.0, AEROPLANE",
            "1000.0, AEROPLANE"
    })
    void testFromDistance_VariousDistances(double distance, TransportMode expected) {
        // Act
        TransportMode result = TransportMode.fromDistance(distance);

        // Assert
        assertEquals(expected, result,
                "Distance " + distance + " should use " + expected);
    }

    @Test
    void testValueOf_MiniVan() {
        // Act
        TransportMode result = TransportMode.valueOf("MINI_VAN");

        // Assert
        assertEquals(TransportMode.MINI_VAN, result, "valueOf should work for MINI_VAN");
    }

    @Test
    void testValueOf_Truck() {
        // Act
        TransportMode result = TransportMode.valueOf("TRUCK");

        // Assert
        assertEquals(TransportMode.TRUCK, result, "valueOf should work for TRUCK");
    }

    @Test
    void testValueOf_Aeroplane() {
        // Act
        TransportMode result = TransportMode.valueOf("AEROPLANE");

        // Assert
        assertEquals(TransportMode.AEROPLANE, result, "valueOf should work for AEROPLANE");
    }

    @Test
    void testToString() {
        // Act & Assert
        assertEquals("MINI_VAN", TransportMode.MINI_VAN.toString(), "MINI_VAN toString should be 'MINI_VAN'");
        assertEquals("TRUCK", TransportMode.TRUCK.toString(), "TRUCK toString should be 'TRUCK'");
        assertEquals("AEROPLANE", TransportMode.AEROPLANE.toString(), "AEROPLANE toString should be 'AEROPLANE'");
    }

    @Test
    void testEnumEquality() {
        // Arrange
        TransportMode miniVan1 = TransportMode.MINI_VAN;
        TransportMode miniVan2 = TransportMode.valueOf("MINI_VAN");

        // Act & Assert
        assertSame(miniVan1, miniVan2, "Enum instances should be the same");
        assertEquals(miniVan1, miniVan2, "Enum instances should be equal");
    }

    @Test
    void testCompareTo() {
        // Act & Assert
        assertTrue(TransportMode.MINI_VAN.compareTo(TransportMode.TRUCK) < 0,
                "MINI_VAN should come before TRUCK");
        assertTrue(TransportMode.TRUCK.compareTo(TransportMode.AEROPLANE) < 0,
                "TRUCK should come before AEROPLANE");
        assertTrue(TransportMode.AEROPLANE.compareTo(TransportMode.MINI_VAN) > 0,
                "AEROPLANE should come after MINI_VAN");
        assertEquals(0, TransportMode.TRUCK.compareTo(TransportMode.TRUCK),
                "Enum should be equal to itself");
    }
}
