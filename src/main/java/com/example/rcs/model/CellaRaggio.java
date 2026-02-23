package com.example.rcs.model;

/**
 * A cell whose signal strength decreases linearly with distance from the centre.
 * The signal is 100% at the centre and 0% at a distance equal to the radius;
 * beyond the radius the signal is always 0%.
 */
public class CellaRaggio extends Cella {

    private final double raggioKm;

    public CellaRaggio(String nome, double latitudine, double longitudine, double raggioKm) {
        super(nome, latitudine, longitudine);
        if (raggioKm <= 0) {
            throw new IllegalArgumentException("Il raggio deve essere un valore positivo.");
        }
        this.raggioKm = raggioKm;
    }

    public double getRaggioKm() {
        return raggioKm;
    }

    /**
     * forza(d) = max(0, 1 - d / raggio) * 100
     */
    @Override
    protected double calcolaForza(double distanzaKm) {
        if (distanzaKm >= raggioKm) {
            return 0.0;
        }
        return (1.0 - distanzaKm / raggioKm) * 100.0;
    }

    @Override
    public String toString() {
        return "CellaRaggio{nome='" + getNome() + "', lat=" + getLatitudine()
                + ", lon=" + getLongitudine() + ", raggio=" + raggioKm + " km}";
    }
}
