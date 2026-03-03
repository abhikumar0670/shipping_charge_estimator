package com.ecommerce.shipping.strategy;

import org.springframework.stereotype.Component;

/**
 * Pricing strategy for Mini Van transport (0–100 km).
 * Rate: ₹3 per km per kg.
 */
@Component
public class MiniVanPricingStrategy implements TransportPricingStrategy {

    private static final double RATE_PER_KM_PER_KG = 3.0;

    @Override
    public double calculateShippingCharge(double distanceKm, double weightInKg) {
        return distanceKm * weightInKg * RATE_PER_KM_PER_KG;
    }

    @Override
    public double getRate() {
        return RATE_PER_KM_PER_KG;
    }

    @Override
    public String getTransportModeName() {
        return "Mini Van";
    }
}
