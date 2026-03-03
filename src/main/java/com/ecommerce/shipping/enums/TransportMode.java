package com.ecommerce.shipping.enums;

/**
 * Enum representing transport modes based on shipping distance.
 * <p>
 * Each transport mode has a distance threshold and per-km-per-kg rate:
 * <ul>
 *   <li>MINI_VAN: 0–100 km, ₹3 per km per kg</li>
 *   <li>TRUCK: 100–500 km, ₹2 per km per kg</li>
 *   <li>AEROPLANE: 500+ km, ₹1 per km per kg</li>
 * </ul>
 * </p>
 */
public enum TransportMode {

    MINI_VAN(0, 100, 3.0, "Mini Van"),
    TRUCK(100, 500, 2.0, "Truck"),
    AEROPLANE(500, Double.MAX_VALUE, 1.0, "Aeroplane");

    private final double minDistanceKm;
    private final double maxDistanceKm;
    private final double ratePerKmPerKg;
    private final String displayName;

    TransportMode(double minDistanceKm, double maxDistanceKm, double ratePerKmPerKg, String displayName) {
        this.minDistanceKm = minDistanceKm;
        this.maxDistanceKm = maxDistanceKm;
        this.ratePerKmPerKg = ratePerKmPerKg;
        this.displayName = displayName;
    }

    public double getMinDistanceKm() {
        return minDistanceKm;
    }

    public double getMaxDistanceKm() {
        return maxDistanceKm;
    }

    public double getRatePerKmPerKg() {
        return ratePerKmPerKg;
    }

    public String getDisplayName() {
        return displayName;
    }

    /**
     * Determines the appropriate transport mode based on the given distance.
     *
     * @param distanceKm the distance in kilometers
     * @return the corresponding TransportMode
     * @throws IllegalArgumentException if distance is negative
     */
    public static TransportMode fromDistance(double distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative: " + distanceKm);
        }
        for (TransportMode mode : values()) {
            if (distanceKm >= mode.minDistanceKm && distanceKm < mode.maxDistanceKm) {
                return mode;
            }
        }
        // Fallback for exactly 500 km (edge case)
        return AEROPLANE;
    }
}
