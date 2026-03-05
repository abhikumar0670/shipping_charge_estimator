package com.ecommerce.shipping.strategy;

import org.springframework.stereotype.Component;

/**
 * Pricing strategy for Aeroplane transport (500+ km).
 * Rate: ₹1 per km per kg.
 */
@Component
public class AeroplanePricingStrategy implements TransportPricingStrategy {

    private static final double RATE = 1.0;

    @Override
    public double calculateShippingCharge(double distanceKm, double weightInKg) {
        return distanceKm * weightInKg * RATE;
    }

    @Override
    public double getRate() { return RATE; }

    @Override
    public String getTransportModeName() { return "AEROPLANE"; }
}
