package com.ecommerce.shipping.strategy;

/**
 * Strategy interface for transport pricing calculations.
 * <p>
 * Implementations calculate shipping costs based on distance and weight
 * for their specific transport mode.
 * </p>
 */
public interface TransportPricingStrategy {

    /**
     * Calculates the shipping charge for a given distance and weight.
     *
     * @param distanceKm  distance in kilometers
     * @param weightInKg  weight of the product in kilograms
     * @return the calculated shipping charge in INR
     */
    double calculateShippingCharge(double distanceKm, double weightInKg);

    /**
     * Returns the rate per km per kg for this transport mode.
     *
     * @return rate in INR per km per kg
     */
    double getRate();

    /**
     * Returns the display name of this transport mode.
     *
     * @return transport mode display name
     */
    String getTransportModeName();
}
