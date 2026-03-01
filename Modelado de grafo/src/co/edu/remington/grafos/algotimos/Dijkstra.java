package src.co.edu.remington.grafos.algotimos;

import co.edu.remington.grafos.modelo.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.Modelo.Municipio;

import java.util.*;

public class Dijkstra {

    public static void calcular(GrafoCasanare grafo, int inicio) {

        Map<Integer, Municipio> municipios = grafo.getMunicipios();

        Map<Integer, Double> distancias = new HashMap<>();
        Set<Integer> visitados = new HashSet<>();

        for (Integer id : municipios.keySet()) {
            distancias.put(id, Double.MAX_VALUE);
        }

        distancias.put(inicio, 0.0);

        while (visitados.size() < municipios.size()) {

            int actual = obtenerMinimo(distancias, visitados);
            visitados.add(actual);

            for (Via via : municipios.get(actual).getVias()) {

                int vecino = via.getDestino();
                double nuevaDistancia = distancias.get(actual) + via.getDistanciaPenalizada();

                if (nuevaDistancia < distancias.get(vecino)) {
                    distancias.put(vecino, nuevaDistancia);
                }
            }
        }

        System.out.println("\nDistancias mínimas desde " + municipios.get(inicio).getNombre());

        for (Integer id : distancias.keySet()) {
            System.out.println(municipios.get(id).getNombre() + ": " + distancias.get(id));
        }
    }

    private static int obtenerMinimo(Map<Integer, Double> distancias, Set<Integer> visitados) {

        double min = Double.MAX_VALUE;
        int nodoMin = -1;

        for (Map.Entry<Integer, Double> entry : distancias.entrySet()) {
            if (!visitados.contains(entry.getKey()) && entry.getValue() < min) {
                min = entry.getValue();
                nodoMin = entry.getKey();
            }
        }

        return nodoMin;
    }
}