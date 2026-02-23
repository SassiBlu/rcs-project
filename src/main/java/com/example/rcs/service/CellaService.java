package com.example.rcs.service;

import com.example.rcs.model.Cella;
import com.example.rcs.model.EventoDiCella;
import com.example.rcs.model.Punto;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service class providing higher-level operations on cells and cell events.
 */
public class CellaService {

    /**
     * Filters the given cells by signal strength at the specified point, returning only those
     * whose strength exceeds the given threshold, sorted from highest to lowest strength.
     *
     * @param celle          list of cells to evaluate
     * @param punto          the reference point
     * @param sogliaMinima   minimum signal strength (exclusive), expressed as a percentage [0.0, 100.0]
     * @return filtered and sorted list of cells
     */
    public List<Cella> filtraEOrdinaPerForza(List<Cella> celle, Punto punto, double sogliaMinima) {
        return celle.stream()
                .filter(c -> c.forza(punto) > sogliaMinima)
                .sorted(Comparator.comparingDouble((Cella c) -> c.forza(punto)).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Extracts all cells from the given events, ordered from the most frequently occurring
     * to the least frequently occurring. Each cell appears exactly once in the result.
     *
     * @param eventi list of cell events
     * @return list of distinct cells ordered by descending event frequency
     */
    public List<Cella> ordinaPerFrequenza(List<EventoDiCella> eventi) {
        Map<String, Long> conteggio = eventi.stream()
                .collect(Collectors.groupingBy(
                        e -> e.getCella().getNome(),
                        Collectors.counting()
                ));

        Map<String, Cella> cellePerId = new LinkedHashMap<>();
        for (EventoDiCella evento : eventi) {
            cellePerId.putIfAbsent(evento.getCella().getNome(), evento.getCella());
        }

        return cellePerId.values().stream()
                .sorted(Comparator.comparingLong((Cella c) -> conteggio.getOrDefault(c.getNome(), 0L)).reversed())
                .collect(Collectors.toList());
    }
}
