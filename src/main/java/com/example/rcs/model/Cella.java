package com.example.rcs.model;

import com.example.rcs.util.GeoUtils;

/**
 * Represents a radio cell positioned at a geographic location.
 * Subclasses define the specific formula used to compute signal strength.
 */
public abstract class Cella {

    private final String nome;
    private final double latitudine;
    private final double longitudine;

    protected Cella(String nome, double latitudine, double longitudine) {
        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("Il nome della cella non può essere nullo o vuoto.");
        }
        this.nome = nome;
        this.latitudine = latitudine;
        this.longitudine = longitudine;
    }

    public String getNome() {
        return nome;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    /**
     * Returns the signal strength (0.0 to 100.0) of this cell at the given point.
     *
     * @param punto the point at which to measure the signal strength
     * @return signal strength as a percentage [0.0, 100.0]
     */
    public final double forza(Punto punto) {
        double distanzaKm = GeoUtils.distanzaKm(
                this.latitudine, this.longitudine,
                punto.getLatitudine(), punto.getLongitudine()
        );
        return calcolaForza(distanzaKm);
    }

    /**
     * Computes the signal strength given the distance in kilometres from this cell's centre.
     *
     * @param distanzaKm distance in kilometres
     * @return signal strength as a percentage [0.0, 100.0]
     */
    protected abstract double calcolaForza(double distanzaKm);

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{nome='" + nome + "', lat=" + latitudine + ", lon=" + longitudine + "}";
    }
}
