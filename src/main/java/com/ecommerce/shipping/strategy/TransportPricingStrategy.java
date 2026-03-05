package com.ecommerce.shipping.strategy;

/**
 * Strategy interface for transport pricing calculations.
 *
 * Each implementation encapsulates the pricing logic for a specific transport mode.
 * This follows the Strategy Pattern so new transport modes can be added
 * without modifying existing code (Open/Closed Principle).
 */
public interface TransportPricingStrategy {

    /**
     * Calculates the base transport cost (before delivery-speed charges).
     *
     * Formula: distance * weight * rate
     *
     * @param distanceKm distance in kilometers
     * @param weightInKg weight of the product in kilograms
     * @return shipping charge in INR (₹)
     */
    double calculateShippingCharge(double distanceKm, double weightInKg);

    /** @return rate per km per kg for this transport mode */
    double getRate();

    /** @return human-readable name of this transport mode */
    String getTransportModeName();
}
