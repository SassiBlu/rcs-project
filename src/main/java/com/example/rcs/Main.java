package com.example.rcs;

import com.example.rcs.model.*;
import com.example.rcs.service.CellaService;

import java.time.Instant;
import java.util.Arrays;
import java.util.List;

/**
 * Demo entry point showing the main features of the model.
 */
public class Main {

    public static void main(String[] args) {
        // --- Costruzione delle celle di esempio ---
        Cella cella1 = new CellaPotenza("cella 1", 45.4616873, 9.0756298, 1.25);
        Cella cella2 = new CellaRaggio("cella 2", 45.4732446, 9.0961433, 10.0);

        List<Cella> celle = Arrays.asList(cella1, cella2);

        // --- Forza rispetto a un punto di riferimento ---
        Punto puntoRiferimento = new Punto(45.4654219, 9.1859243);

        System.out.println("=== Forza delle celle nel punto di riferimento ===");
        for (Cella c : celle) {
            System.out.printf("  %-10s -> %.2f%%%n", c.getNome(), c.forza(puntoRiferimento));
        }

        // --- Filtro e ordinamento per forza ---
        CellaService service = new CellaService();
        double soglia = 5.0;

        System.out.printf("%n=== Celle con forza > %.1f%% (ordinate decrescente) ===%n", soglia);
        List<Cella> filtrate = service.filtraEOrdinaPerForza(celle, puntoRiferimento, soglia);
        if (filtrate.isEmpty()) {
            System.out.println("  Nessuna cella supera la soglia.");
        } else {
            for (Cella c : filtrate) {
                System.out.printf("  %-10s -> %.2f%%%n", c.getNome(), c.forza(puntoRiferimento));
            }
        }

        // --- Frequenza degli eventi ---
        List<EventoDiCella> eventi = Arrays.asList(
                new EventoDiCella(Instant.parse("2023-06-21T08:00:00Z"), TipologiaEvento.CONNECTED,    cella1),
                new EventoDiCella(Instant.parse("2023-06-21T08:05:00Z"), TipologiaEvento.DISCONNECTED, cella1),
                new EventoDiCella(Instant.parse("2023-06-21T08:10:00Z"), TipologiaEvento.CONNECTED,    cella2),
                new EventoDiCella(Instant.parse("2023-06-21T08:15:00Z"), TipologiaEvento.CONNECTED,    cella1),
                new EventoDiCella(Instant.parse("2023-06-21T08:20:00Z"), TipologiaEvento.DISCONNECTED, cella2)
        );

        System.out.println("\n=== Celle ordinate per frequenza eventi ===");
        List<Cella> perFrequenza = service.ordinaPerFrequenza(eventi);
        for (Cella c : perFrequenza) {
            System.out.println("  " + c.getNome());
        }
    }
}
