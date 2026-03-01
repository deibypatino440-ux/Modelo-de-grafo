package src.co.edu.remington.grafos.algotimos;

import co.edu.remington.grafos.modelo.*;

import java.util.*;

public class RecorridoBFS {

    public static void recorrer(GrafoCasanare grafo, int inicio) {

        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();

        cola.add(inicio);
        visitados.add(inicio);

        Map<Integer, Municipio> municipios = grafo.getMunicipios();

        while (!cola.isEmpty()) {

            int actual = cola.poll();
            System.out.println("Visitando: " + municipios.get(actual).getNombre());

            for (Via via : municipios.get(actual).getVias()) {
                int vecino = via.getDestino();

                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }
    }
}