package src.co.edu.remington.grafos.algotimos;

import co.edu.remington.grafos.modelo.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.Modelo.Municipio;
import src.co.edu.remington.grafos.Modelo.Via;

import java.util.*;

public class Conectividad {

    public static boolean esConexo(GrafoCasanare grafo) {

        Map<Integer, Municipio> municipios = grafo.getMunicipios();

        if (municipios.isEmpty()) return true;

        Set<Integer> visitados = new HashSet<>();
        Queue<Integer> cola = new LinkedList<>();

        int inicio = municipios.keySet().iterator().next();
        cola.add(inicio);
        visitados.add(inicio);

        while (!cola.isEmpty()) {
            int actual = cola.poll();

            for (Via via : municipios.get(actual).getVias()) {
                int vecino = via.getDestino();

                if (!visitados.contains(vecino)) {
                    visitados.add(vecino);
                    cola.add(vecino);
                }
            }
        }

        return visitados.size() == municipios.size();
    }
}