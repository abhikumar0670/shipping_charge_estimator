package com.ecommerce.shipping.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for transport pricing strategy implementations.
 */
class TransportPricingStrategyTest {

    // --- MiniVanPricingStrategy ---

    @Test
    void testMiniVanRate() {
        MiniVanPricingStrategy strategy = new MiniVanPricingStrategy();
        assertEquals(3.0, strategy.getRate());
        assertEquals("MINI_VAN", strategy.getTransportModeName());
    }

    @Test
    void testMiniVanCalculation() {
        MiniVanPricingStrategy strategy = new MiniVanPricingStrategy();
        // distance=50 km, weight=2 kg → 50 * 2 * 3 = 300
        double charge = strategy.calculateShippingCharge(50.0, 2.0);
        assertEquals(300.0, charge, 0.001);
    }

    @Test
    void testMiniVanZeroWeight() {
        MiniVanPricingStrategy strategy = new MiniVanPricingStrategy();
        assertEquals(0.0, strategy.calculateShippingCharge(50.0, 0.0), 0.001);
    }

    // --- TruckPricingStrategy ---

    @Test
    void testTruckRate() {
        TruckPricingStrategy strategy = new TruckPricingStrategy();
        assertEquals(2.0, strategy.getRate());
        assertEquals("TRUCK", strategy.getTransportModeName());
    }

    @Test
    void testTruckCalculation() {
        TruckPricingStrategy strategy = new TruckPricingStrategy();
        // distance=200 km, weight=5 kg → 200 * 5 * 2 = 2000
        double charge = strategy.calculateShippingCharge(200.0, 5.0);
        assertEquals(2000.0, charge, 0.001);
    }

    // --- AeroplanePricingStrategy ---

    @Test
    void testAeroplaneRate() {
        AeroplanePricingStrategy strategy = new AeroplanePricingStrategy();
        assertEquals(1.0, strategy.getRate());
        assertEquals("AEROPLANE", strategy.getTransportModeName());
    }

    @Test
    void testAeroplaneCalculation() {
        AeroplanePricingStrategy strategy = new AeroplanePricingStrategy();
        // distance=1000 km, weight=3 kg → 1000 * 3 * 1 = 3000
        double charge = strategy.calculateShippingCharge(1000.0, 3.0);
        assertEquals(3000.0, charge, 0.001);
    }

    // --- TransportPricingStrategyFactory ---

    @Test
    void testFactoryReturnsMiniVanForShortDistance() {
        TransportPricingStrategyFactory factory = new TransportPricingStrategyFactory(
                java.util.List.of(
                        new MiniVanPricingStrategy(),
                        new TruckPricingStrategy(),
                        new AeroplanePricingStrategy()
                ));
        TransportPricingStrategy strategy = factory.getStrategy(50.0);
        assertEquals("MINI_VAN", strategy.getTransportModeName());
    }

    @Test
    void testFactoryReturnsTruckForMediumDistance() {
        TransportPricingStrategyFactory factory = new TransportPricingStrategyFactory(
                java.util.List.of(
                        new MiniVanPricingStrategy(),
                        new TruckPricingStrategy(),
                        new AeroplanePricingStrategy()
                ));
        TransportPricingStrategy strategy = factory.getStrategy(250.0);
        assertEquals("TRUCK", strategy.getTransportModeName());
    }

    @Test
    void testFactoryReturnsAeroplaneForLongDistance() {
        TransportPricingStrategyFactory factory = new TransportPricingStrategyFactory(
                java.util.List.of(
                        new MiniVanPricingStrategy(),
                        new TruckPricingStrategy(),
                        new AeroplanePricingStrategy()
                ));
        TransportPricingStrategy strategy = factory.getStrategy(600.0);
        assertEquals("AEROPLANE", strategy.getTransportModeName());
    }
}
