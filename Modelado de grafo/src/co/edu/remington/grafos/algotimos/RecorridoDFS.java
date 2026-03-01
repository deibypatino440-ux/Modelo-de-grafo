package src.co.edu.remington.grafos.algotimos;

import co.edu.remington.grafos.modelo.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.Modelo.Municipio;

import java.util.*;

public class RecorridoDFS {

    public static void recorrer(GrafoCasanare grafo, int inicio) {
        Set<Integer> visitados = new HashSet<>();
        dfs(grafo, inicio, visitados);
    }

    private static void dfs(GrafoCasanare grafo, int actual, Set<Integer> visitados) {

        visitados.add(actual);

        Map<Integer, Municipio> municipios = grafo.getMunicipios();

        System.out.println("Visitando: " + municipios.get(actual).getNombre());

        for (Via via : municipios.get(actual).getVias()) {
            int vecino = via.getDestino();

            if (!visitados.contains(vecino)) {
                dfs(grafo, vecino, visitados);
            }
        }
    }
}