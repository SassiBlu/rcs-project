package com.example.rcs.model;

import java.time.Instant;

/**
 * Represents a cell event (connection or disconnection) recorded at a specific point in time.
 */
public class EventoDiCella {

    private final Instant timestamp;
    private final TipologiaEvento tipologia;
    private final Cella cella;

    public EventoDiCella(Instant timestamp, TipologiaEvento tipologia, Cella cella) {
        if (timestamp == null) {
            throw new IllegalArgumentException("Il timestamp non può essere nullo.");
        }
        if (tipologia == null) {
            throw new IllegalArgumentException("La tipologia non può essere nulla.");
        }
        if (cella == null) {
            throw new IllegalArgumentException("La cella non può essere nulla.");
        }
        this.timestamp = timestamp;
        this.tipologia = tipologia;
        this.cella = cella;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public TipologiaEvento getTipologia() {
        return tipologia;
    }

    public Cella getCella() {
        return cella;
    }

    @Override
    public String toString() {
        return "EventoDiCella{timestamp=" + timestamp + ", tipologia=" + tipologia
                + ", cella=" + cella.getNome() + "}";
    }
}
