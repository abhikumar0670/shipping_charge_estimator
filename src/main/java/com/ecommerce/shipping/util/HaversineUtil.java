package com.ecommerce.shipping.util;

/**
 * Utility class for geographic distance calculations using the Haversine formula.
 *
 * The Haversine formula calculates the great-circle distance between two points
 * on a sphere given their latitudes and longitudes.
 *
 * Formula:
 *   a = sin²(Δlat/2) + cos(lat1) * cos(lat2) * sin²(Δlng/2)
 *   c = 2 * atan2(√a, √(1-a))
 *   d = R * c     where R = 6,371 km (Earth's mean radius)
 */
public final class HaversineUtil {

    /** Earth's mean radius in kilometers */
    private static final double EARTH_RADIUS_KM = 6371.0;

    private HaversineUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * Calculates the great-circle distance between two points.
     *
     * @param lat1 latitude of point 1 (degrees)
     * @param lon1 longitude of point 1 (degrees)
     * @param lat2 latitude of point 2 (degrees)
     * @param lon2 longitude of point 2 (degrees)
     * @return distance in kilometers
     * @throws IllegalArgumentException if coordinates are out of valid range
     */
    public static double calculateDistance(double lat1, double lon1,
                                           double lat2, double lon2) {
        validateCoordinates(lat1, lon1);
        validateCoordinates(lat2, lon2);

        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double radLat1 = Math.toRadians(lat1);
        double radLat2 = Math.toRadians(lat2);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                 + Math.cos(radLat1) * Math.cos(radLat2)
                 * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }

    /**
     * Validates latitude and longitude ranges.
     */
    private static void validateCoordinates(double lat, double lon) {
        if (lat < -90.0 || lat > 90.0) {
            throw new IllegalArgumentException(
                    "Invalid latitude: " + lat + ". Must be between -90 and 90.");
        }
        if (lon < -180.0 || lon > 180.0) {
            throw new IllegalArgumentException(
                    "Invalid longitude: " + lon + ". Must be between -180 and 180.");
        }
    }
}
