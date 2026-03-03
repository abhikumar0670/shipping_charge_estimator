package com.ecommerce.shipping.util;

/**
 * Utility class for geographic distance calculations using the Haversine formula.
 * <p>
 * The Haversine formula determines the great-circle distance between two points
 * on a sphere given their longitudes and latitudes. This is used to calculate
 * shipping distances between sellers, warehouses, and customers.
 * </p>
 */
public final class HaversineUtil {

    /** Earth's mean radius in kilometers */
    private static final double EARTH_RADIUS_KM = 6371.0;

    // Private constructor to prevent instantiation
    private HaversineUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Calculates the great-circle distance between two geographic points
     * using the Haversine formula.
     *
     * @param lat1 latitude of point 1 in degrees
     * @param lon1 longitude of point 1 in degrees
     * @param lat2 latitude of point 2 in degrees
     * @param lon2 longitude of point 2 in degrees
     * @return distance in kilometers
     * @throws IllegalArgumentException if any coordinate is null or out of valid range
     */
    public static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        validateCoordinates(lat1, lon1);
        validateCoordinates(lat2, lon2);

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double lat1Rad = Math.toRadians(lat1);
        double lat2Rad = Math.toRadians(lat2);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(lat1Rad) * Math.cos(lat2Rad)
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }

    /**
     * Validates that the given latitude and longitude are within valid ranges.
     *
     * @param latitude  latitude in degrees (-90 to 90)
     * @param longitude longitude in degrees (-180 to 180)
     * @throws IllegalArgumentException if coordinates are out of range
     */
    private static void validateCoordinates(double latitude, double longitude) {
        if (latitude < -90.0 || latitude > 90.0) {
            throw new IllegalArgumentException(
                    "Invalid latitude: " + latitude + ". Must be between -90 and 90 degrees.");
        }
        if (longitude < -180.0 || longitude > 180.0) {
            throw new IllegalArgumentException(
                    "Invalid longitude: " + longitude + ". Must be between -180 and 180 degrees.");
        }
    }
}
