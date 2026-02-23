package com.example.rcs;

import com.example.rcs.model.CellaPotenza;
import com.example.rcs.model.CellaRaggio;
import com.example.rcs.model.Punto;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CellaTest {

    private static final double DELTA = 0.01;

    // ---- CellaRaggio ----

    @Test
    void raggioForza_alCentro_e100() {
        CellaRaggio cella = new CellaRaggio("test", 45.0, 9.0, 10.0);
        Punto centro = new Punto(45.0, 9.0);
        assertEquals(100.0, cella.forza(centro), DELTA);
    }

    @Test
    void raggioForza_oltreRaggio_e0() {
        CellaRaggio cella = new CellaRaggio("test", 45.0, 9.0, 1.0);
        // punto a circa 111 km di distanza
        Punto lontano = new Punto(46.0, 9.0);
        assertEquals(0.0, cella.forza(lontano), DELTA);
    }

    @Test
    void raggioForza_aMetaRaggio_e50() {
        // usiamo la cella con centro esatto e un punto a metà raggio calcolato analiticamente
        double raggioKm = 10.0;
        CellaRaggio cella = new CellaRaggio("test", 0.0, 0.0, raggioKm);
        // un punto sull'equatore a ~5 km: delta_lon ≈ 5 / 111.32 ≈ 0.04491°
        Punto meta = new Punto(0.0, 0.04491);
        double forza = cella.forza(meta);
        assertTrue(forza > 40.0 && forza < 60.0,
                "La forza a metà raggio dovrebbe essere circa 50%, era " + forza);
    }

    @Test
    void raggioIllegalArgument_raggioNonPositivo() {
        assertThrows(IllegalArgumentException.class,
                () -> new CellaRaggio("test", 45.0, 9.0, 0.0));
    }

    // ---- CellaPotenza ----

    @Test
    void potenzaForza_alCentro_e100() {
        CellaPotenza cella = new CellaPotenza("test", 45.0, 9.0, 1.25);
        Punto centro = new Punto(45.0, 9.0);
        assertEquals(100.0, cella.forza(centro), DELTA);
    }

    @Test
    void potenzaForza_diminuisceConDistanza() {
        CellaPotenza cella = new CellaPotenza("test", 0.0, 0.0, 1.25);
        Punto vicino = new Punto(0.0, 0.009); // ~1 km
        Punto lontano = new Punto(0.0, 0.09); // ~10 km
        assertTrue(cella.forza(vicino) > cella.forza(lontano));
    }

    @Test
    void potenzaIllegalArgument_potenzaMinimaInvalida() {
        assertThrows(IllegalArgumentException.class,
                () -> new CellaPotenza("test", 45.0, 9.0, 1.0));
    }
}
