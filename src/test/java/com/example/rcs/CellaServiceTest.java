package com.example.rcs;

import com.example.rcs.model.*;
import com.example.rcs.service.CellaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CellaServiceTest {

    private CellaService service;
    private Cella cella1;
    private Cella cella2;
    private Cella cella3;

    @BeforeEach
    void setUp() {
        service = new CellaService();
        // cella centrata sull'origine: segnale forte vicino all'origine
        cella1 = new CellaRaggio("cella1", 0.0, 0.0, 50.0);
        // cella lontana: segnale debole vicino all'origine
        cella2 = new CellaRaggio("cella2", 1.0, 1.0, 5.0);
        cella3 = new CellaPotenza("cella3", 0.0, 0.0, 1.25);
    }

    // ---- filtraEOrdinaPerForza ----

    @Test
    void filtra_restituisceSoloCelleOltreSoglia() {
        Punto origine = new Punto(0.0, 0.0);
        List<Cella> risultato = service.filtraEOrdinaPerForza(
                Arrays.asList(cella1, cella2), origine, 50.0);
        // cella1 ha forza 100% all'origine; cella2 ha forza 0% all'origine (fuori raggio)
        assertEquals(1, risultato.size());
        assertEquals("cella1", risultato.get(0).getNome());
    }

    @Test
    void filtra_ordinamentoDecrescente() {
        Punto origine = new Punto(0.0, 0.0);
        // cella3 e cella1 hanno entrambe centro all'origine: forza 100%
        // aggiungiamo una cella con forza intermedia
        Cella cellaMedia = new CellaRaggio("cellaMedia", 0.0, 0.09, 50.0); // ~10 km
        List<Cella> risultato = service.filtraEOrdinaPerForza(
                Arrays.asList(cellaMedia, cella1), origine, 0.0);
        assertEquals("cella1", risultato.get(0).getNome());
    }

    @Test
    void filtra_listaVuota_restituisceListaVuota() {
        List<Cella> risultato = service.filtraEOrdinaPerForza(
                Collections.emptyList(), new Punto(0.0, 0.0), 0.0);
        assertTrue(risultato.isEmpty());
    }

    @Test
    void filtra_nessunaCellaOltreSoglia_restituisceListaVuota() {
        Punto lontano = new Punto(10.0, 10.0);
        List<Cella> risultato = service.filtraEOrdinaPerForza(
                Arrays.asList(cella1, cella2), lontano, 99.0);
        assertTrue(risultato.isEmpty());
    }

    // ---- ordinaPerFrequenza ----

    @Test
    void frequenza_ordinaCorrettamente() {
        List<EventoDiCella> eventi = Arrays.asList(
                new EventoDiCella(Instant.now(), TipologiaEvento.CONNECTED,    cella1),
                new EventoDiCella(Instant.now(), TipologiaEvento.DISCONNECTED, cella1),
                new EventoDiCella(Instant.now(), TipologiaEvento.CONNECTED,    cella2),
                new EventoDiCella(Instant.now(), TipologiaEvento.CONNECTED,    cella1),
                new EventoDiCella(Instant.now(), TipologiaEvento.DISCONNECTED, cella2)
        );
        List<Cella> risultato = service.ordinaPerFrequenza(eventi);
        assertEquals("cella1", risultato.get(0).getNome()); // 3 eventi
        assertEquals("cella2", risultato.get(1).getNome()); // 2 eventi
    }

    @Test
    void frequenza_cellaAppareUnaVolta() {
        List<EventoDiCella> eventi = Arrays.asList(
                new EventoDiCella(Instant.now(), TipologiaEvento.CONNECTED, cella1),
                new EventoDiCella(Instant.now(), TipologiaEvento.CONNECTED, cella1)
        );
        List<Cella> risultato = service.ordinaPerFrequenza(eventi);
        assertEquals(1, risultato.size());
    }

    @Test
    void frequenza_listaVuota_restituisceListaVuota() {
        List<Cella> risultato = service.ordinaPerFrequenza(Collections.emptyList());
        assertTrue(risultato.isEmpty());
    }
}
