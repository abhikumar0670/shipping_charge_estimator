package com.ecommerce.shipping.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link DeliverySpeed} enum.
 */
class DeliverySpeedTest {

    @Test
    void testStandardDeliveryConstants() {
        // Arrange & Act
        DeliverySpeed standard = DeliverySpeed.STANDARD;

        // Assert
        assertEquals(10.0, standard.getBaseCharge(), "Standard base charge should be 10.0");
        assertEquals(0.0, standard.getExtraChargePerKg(), "Standard extra charge per kg should be 0.0");
        assertEquals("Standard Delivery", standard.getDisplayName(), "Standard display name should be 'Standard Delivery'");
    }

    @Test
    void testExpressDeliveryConstants() {
        // Arrange & Act
        DeliverySpeed express = DeliverySpeed.EXPRESS;

        // Assert
        assertEquals(10.0, express.getBaseCharge(), "Express base charge should be 10.0");
        assertEquals(1.2, express.getExtraChargePerKg(), "Express extra charge per kg should be 1.2");
        assertEquals("Express Delivery", express.getDisplayName(), "Express display name should be 'Express Delivery'");
    }

    @Test
    void testEnumValuesCount() {
        // Arrange & Act
        DeliverySpeed[] values = DeliverySpeed.values();

        // Assert
        assertEquals(2, values.length, "Should have exactly 2 delivery speed options");
    }

    @Test
    void testEnumValues() {
        // Arrange & Act
        DeliverySpeed[] values = DeliverySpeed.values();

        // Assert
        assertArrayEquals(new DeliverySpeed[]{DeliverySpeed.STANDARD, DeliverySpeed.EXPRESS}, values,
                "Enum values should be STANDARD and EXPRESS in order");
    }

    @Test
    void testFromString_Standard() {
        // Arrange
        String value = "STANDARD";

        // Act
        DeliverySpeed result = DeliverySpeed.fromString(value);

        // Assert
        assertEquals(DeliverySpeed.STANDARD, result, "Should parse 'STANDARD' correctly");
    }

    @Test
    void testFromString_Express() {
        // Arrange
        String value = "EXPRESS";

        // Act
        DeliverySpeed result = DeliverySpeed.fromString(value);

        // Assert
        assertEquals(DeliverySpeed.EXPRESS, result, "Should parse 'EXPRESS' correctly");
    }

    @ParameterizedTest
    @ValueSource(strings = {"standard", "STANDARD", "Standard", "sTaNdArD"})
    void testFromString_CaseInsensitive_Standard(String value) {
        // Act
        DeliverySpeed result = DeliverySpeed.fromString(value);

        // Assert
        assertEquals(DeliverySpeed.STANDARD, result, "Should parse STANDARD case-insensitively");
    }

    @ParameterizedTest
    @ValueSource(strings = {"express", "EXPRESS", "Express", "eXpReSs"})
    void testFromString_CaseInsensitive_Express(String value) {
        // Act
        DeliverySpeed result = DeliverySpeed.fromString(value);

        // Assert
        assertEquals(DeliverySpeed.EXPRESS, result, "Should parse EXPRESS case-insensitively");
    }

    @Test
    void testFromString_WithWhitespace() {
        // Arrange
        String value = "  STANDARD  ";

        // Act
        DeliverySpeed result = DeliverySpeed.fromString(value);

        // Assert
        assertEquals(DeliverySpeed.STANDARD, result, "Should handle whitespace correctly");
    }

    @Test
    void testFromString_Null() {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString(null),
                "Should throw exception for null value");
        assertTrue(exception.getMessage().contains("null"), "Exception message should mention null");
    }

    @Test
    void testFromString_Blank() {
        // Arrange
        String value = "   ";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString(value),
                "Should throw exception for blank value");
        assertTrue(exception.getMessage().contains("blank"), "Exception message should mention blank");
    }

    @Test
    void testFromString_Empty() {
        // Arrange
        String value = "";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString(value),
                "Should throw exception for empty value");
    }

    @ParameterizedTest
    @ValueSource(strings = {"FAST", "SLOW", "IMMEDIATE", "NORMAL", "123"})
    void testFromString_InvalidValue(String value) {
        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString(value),
                "Should throw exception for invalid value: " + value);
        assertTrue(exception.getMessage().contains("Invalid delivery speed"),
                "Exception message should indicate invalid delivery speed");
    }

    @Test
    void testFromString_ShowsSupportedValues() {
        // Arrange
        String invalidValue = "FAST";

        // Act & Assert
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString(invalidValue));
        assertTrue(exception.getMessage().contains("STANDARD"),
                "Exception should list STANDARD as supported value");
        assertTrue(exception.getMessage().contains("EXPRESS"),
                "Exception should list EXPRESS as supported value");
    }

    @Test
    void testValueOf_Standard() {
        // Act
        DeliverySpeed result = DeliverySpeed.valueOf("STANDARD");

        // Assert
        assertEquals(DeliverySpeed.STANDARD, result, "valueOf should work for STANDARD");
    }

    @Test
    void testValueOf_Express() {
        // Act
        DeliverySpeed result = DeliverySpeed.valueOf("EXPRESS");

        // Assert
        assertEquals(DeliverySpeed.EXPRESS, result, "valueOf should work for EXPRESS");
    }

    @Test
    void testToString() {
        // Act & Assert
        assertEquals("STANDARD", DeliverySpeed.STANDARD.toString(), "STANDARD toString should be 'STANDARD'");
        assertEquals("EXPRESS", DeliverySpeed.EXPRESS.toString(), "EXPRESS toString should be 'EXPRESS'");
    }

    @Test
    void testEnumEquality() {
        // Arrange
        DeliverySpeed standard1 = DeliverySpeed.STANDARD;
        DeliverySpeed standard2 = DeliverySpeed.valueOf("STANDARD");

        // Act & Assert
        assertSame(standard1, standard2, "Enum instances should be the same");
        assertEquals(standard1, standard2, "Enum instances should be equal");
    }

    @Test
    void testCompareTo() {
        // Act & Assert
        assertTrue(DeliverySpeed.STANDARD.compareTo(DeliverySpeed.EXPRESS) < 0,
                "STANDARD should come before EXPRESS in enum declaration");
        assertTrue(DeliverySpeed.EXPRESS.compareTo(DeliverySpeed.STANDARD) > 0,
                "EXPRESS should come after STANDARD in enum declaration");
        assertEquals(0, DeliverySpeed.STANDARD.compareTo(DeliverySpeed.STANDARD),
                "Enum should be equal to itself");
    }
}
