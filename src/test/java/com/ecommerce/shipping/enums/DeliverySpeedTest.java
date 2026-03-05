package com.ecommerce.shipping.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link DeliverySpeed}.
 */
class DeliverySpeedTest {

    @Test
    void testStandardValues() {
        DeliverySpeed speed = DeliverySpeed.STANDARD;
        assertEquals(10.0, speed.getBaseCharge());
        assertEquals(0.0, speed.getExtraChargePerKg());
        assertEquals("Standard", speed.getDisplayName());
    }

    @Test
    void testExpressValues() {
        DeliverySpeed speed = DeliverySpeed.EXPRESS;
        assertEquals(10.0, speed.getBaseCharge());
        assertEquals(1.2, speed.getExtraChargePerKg());
        assertEquals("Express", speed.getDisplayName());
    }

    @Test
    void testFromStringStandard() {
        assertEquals(DeliverySpeed.STANDARD, DeliverySpeed.fromString("standard"));
        assertEquals(DeliverySpeed.STANDARD, DeliverySpeed.fromString("STANDARD"));
        assertEquals(DeliverySpeed.STANDARD, DeliverySpeed.fromString("Standard"));
    }

    @Test
    void testFromStringExpress() {
        assertEquals(DeliverySpeed.EXPRESS, DeliverySpeed.fromString("express"));
        assertEquals(DeliverySpeed.EXPRESS, DeliverySpeed.fromString("EXPRESS"));
    }

    @Test
    void testFromStringNullThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> DeliverySpeed.fromString(null));
    }

    @Test
    void testFromStringBlankThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> DeliverySpeed.fromString("  "));
    }

    @Test
    void testFromStringInvalidThrowsException() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> DeliverySpeed.fromString("FAST"));
        assertTrue(ex.getMessage().contains("FAST"));
    }
}
