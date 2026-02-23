package com.example.rcs.model;

/**
 * Represents a geographic point identified by latitude and longitude.
 */
public class Punto {

    private final double latitudine;
    private final double longitudine;

    public Punto(double latitudine, double longitudine) {
        this.latitudine = latitudine;
        this.longitudine = longitudine;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    @Override
    public String toString() {
        return "Punto{lat=" + latitudine + ", lon=" + longitudine + "}";
    }
}
