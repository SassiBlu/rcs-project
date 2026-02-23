package com.example.rcs.util;

/**
 * Geographic utility methods.
 */
public final class GeoUtils {

    private static final double EARTH_RADIUS_KM = 6371.0;

    private GeoUtils() {
        // utility class
    }

    /**
     * Computes the great-circle distance between two geographic coordinates
     * using the Haversine formula.
     *
     * @param lat1 latitude of the first point (degrees)
     * @param lon1 longitude of the first point (degrees)
     * @param lat2 latitude of the second point (degrees)
     * @param lon2 longitude of the second point (degrees)
     * @return distance in kilometres
     */
    public static double distanzaKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS_KM * c;
    }
}
