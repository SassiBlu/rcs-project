package com.example.rcs.model;

/**
 * A cell whose signal strength follows the formula 1 / (potenza^distanzaKm).
 * At distance 0 the signal is 100%; it asymptotically approaches 0 as distance grows.
 */
public class CellaPotenza extends Cella {

    private final double potenza;

    public CellaPotenza(String nome, double latitudine, double longitudine, double potenza) {
        super(nome, latitudine, longitudine);
        if (potenza <= 1.0) {
            throw new IllegalArgumentException("La potenza deve essere un valore maggiore di 1.");
        }
        this.potenza = potenza;
    }

    public double getPotenza() {
        return potenza;
    }

    /**
     * forza(d) = 1 / (potenza^d) * 100
     */
    @Override
    protected double calcolaForza(double distanzaKm) {
        return (1.0 / Math.pow(potenza, distanzaKm)) * 100.0;
    }

    @Override
    public String toString() {
        return "CellaPotenza{nome='" + getNome() + "', lat=" + getLatitudine()
                + ", lon=" + getLongitudine() + ", potenza=" + potenza + "}";
    }
}
