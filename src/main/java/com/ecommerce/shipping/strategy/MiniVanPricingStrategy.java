package com.ecommerce.shipping.strategy;

import org.springframework.stereotype.Component;

/**
 * Pricing strategy for Mini Van transport (0–100 km).
 * Rate: ₹3 per km per kg.
 */
@Component
public class MiniVanPricingStrategy implements TransportPricingStrategy {

    private static final double RATE = 3.0;

    @Override
    public double calculateShippingCharge(double distanceKm, double weightInKg) {
        return distanceKm * weightInKg * RATE;
    }

    @Override
    public double getRate() { return RATE; }

    @Override
    public String getTransportModeName() { return "MINI_VAN"; }
}
