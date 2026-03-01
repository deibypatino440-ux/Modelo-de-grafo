package src.co.edu.remington.grafos.utilidades;

import co.edu.remington.grafos.modelo.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.Modelo.Municipio;

import java.util.*;

public class MatrizAdyacencia {

    public static void mostrar(GrafoCasanare grafo) {

        Map<Integer, Municipio> municipios = grafo.getMunicipios();
        int n = municipios.size();

        double[][] matriz = new double[n][n];

        for (Municipio m : municipios.values()) {
            for (Via via : m.getVias()) {
                matriz[m.getId()][via.getDestino()] = via.getDistancia();
            }
        }

        System.out.println("\nMatriz de Adyacencia:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}