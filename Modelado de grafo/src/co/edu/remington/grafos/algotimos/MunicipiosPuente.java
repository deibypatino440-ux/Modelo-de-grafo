package src.co.edu.remington.grafos.algotimos;

import co.edu.remington.grafos.modelo.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.Modelo.Municipio;

import java.util.*;

public class MunicipiosPuente {

    private static int tiempo;

    public static void encontrarPuentes(GrafoCasanare grafo) {

        Map<Integer, Municipio> municipios = grafo.getMunicipios();

        Map<Integer, Integer> descubrimiento = new HashMap<>();
        Map<Integer, Integer> bajo = new HashMap<>();
        Set<Integer> visitados = new HashSet<>();
        Set<Integer> articulaciones = new HashSet<>();

        tiempo = 0;

        for (Integer id : municipios.keySet()) {
            if (!visitados.contains(id)) {
                dfs(grafo, id, -1, visitados, descubrimiento, bajo, articulaciones);
            }
        }

        System.out.println("\nMunicipios puente:");
        for (Integer id : articulaciones) {
            System.out.println(municipios.get(id).getNombre());
        }
    }

    private static void dfs(GrafoCasanare grafo, int actual, int padre,
                            Set<Integer> visitados,
                            Map<Integer, Integer> disc,
                            Map<Integer, Integer> low,
                            Set<Integer> articulaciones) {

        visitados.add(actual);
        disc.put(actual, ++tiempo);
        low.put(actual, tiempo);

        int hijos = 0;

        for (Via via : grafo.getMunicipios().get(actual).getVias()) {
            int vecino = via.getDestino();

            if (vecino == padre) continue;

            if (!visitados.contains(vecino)) {

                hijos++;
                dfs(grafo, vecino, actual, visitados, disc, low, articulaciones);

                low.put(actual, Math.min(low.get(actual), low.get(vecino)));

                if (padre != -1 && low.get(vecino) >= disc.get(actual)) {
                    articulaciones.add(actual);
                }

            } else {
                low.put(actual, Math.min(low.get(actual), disc.get(vecino)));
            }
        }

        if (padre == -1 && hijos > 1) {
            articulaciones.add(actual);
        }
    }
}
