package com.ecommerce.shipping.strategy;

import org.springframework.stereotype.Component;

/**
 * Pricing strategy for Truck transport (100–500 km).
 * Rate: ₹2 per km per kg.
 */
@Component
public class TruckPricingStrategy implements TransportPricingStrategy {

    private static final double RATE = 2.0;

    @Override
    public double calculateShippingCharge(double distanceKm, double weightInKg) {
        return distanceKm * weightInKg * RATE;
    }

    @Override
    public double getRate() { return RATE; }

    @Override
    public String getTransportModeName() { return "TRUCK"; }
}
