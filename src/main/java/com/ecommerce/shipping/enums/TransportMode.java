package com.ecommerce.shipping.enums;

/**
 * Transport modes determined by shipping distance.
 *
 * Rules:
 *   0–100 km   → MINI_VAN   → ₹3 per km per kg
 *   100–500 km → TRUCK      → ₹2 per km per kg
 *   500+ km    → AEROPLANE  → ₹1 per km per kg
 */
public enum TransportMode {

    MINI_VAN(0, 100, 3.0, "Mini Van"),
    TRUCK(100, 500, 2.0, "Truck"),
    AEROPLANE(500, Double.MAX_VALUE, 1.0, "Aeroplane");

    private final double minDistanceKm;
    private final double maxDistanceKm;
    private final double ratePerKmPerKg;
    private final String displayName;

    TransportMode(double minDistanceKm, double maxDistanceKm,
                  double ratePerKmPerKg, String displayName) {
        this.minDistanceKm = minDistanceKm;
        this.maxDistanceKm = maxDistanceKm;
        this.ratePerKmPerKg = ratePerKmPerKg;
        this.displayName = displayName;
    }

    public double getMinDistanceKm()  { return minDistanceKm; }
    public double getMaxDistanceKm()  { return maxDistanceKm; }
    public double getRatePerKmPerKg() { return ratePerKmPerKg; }
    public String getDisplayName()    { return displayName; }

    /**
     * Determines the transport mode based on distance.
     *
     * @param distanceKm distance in kilometers
     * @return the matching TransportMode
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
        return AEROPLANE; // fallback for boundary
    }
}
