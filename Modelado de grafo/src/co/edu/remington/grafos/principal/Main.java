package src.co.edu.remington.grafos.principal;

import co.edu.remington.grafos.modelo.*;
import co.edu.remington.grafos.algoritmos.*;
import co.edu.remington.grafos.utilidades.*;
import src.co.edu.remington.grafos.Modelo.GrafoCasanare;
import src.co.edu.remington.grafos.algotimos.Conectividad;
import src.co.edu.remington.grafos.algotimos.Dijkstra;
import src.co.edu.remington.grafos.algotimos.RecorridoBFS;
import src.co.edu.remington.grafos.utilidades.MatrizAdyacencia;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        GrafoCasanare grafo = new GrafoCasanare();
        Scanner sc = new Scanner(System.in);

        // Datos iniciales
        grafo.agregarMunicipio(0, "Yopal");
        grafo.agregarMunicipio(1, "Aguazul");
        grafo.agregarMunicipio(2, "Villanueva");
        grafo.agregarMunicipio(3, "Monterrey");
        grafo.agregarMunicipio(4, "Tauramena");

        grafo.agregarVia(0, 1, 20, "Bueno");
        grafo.agregarVia(1, 2, 15, "Bueno");
        grafo.agregarVia(2, 3, 10, "Regular");
        grafo.agregarVia(3, 4, 12, "Bueno");
        grafo.agregarVia(0, 4, 50, "Malo");

        int opcion;

        do {
            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Listar municipios");
            System.out.println("2. Ruta más corta (Dijkstra)");
            System.out.println("3. Recorrido BFS");
            System.out.println("4. Recorrido DFS");
            System.out.println("5. Mostrar matriz de adyacencia");
            System.out.println("6. Verificar si el grafo es conexo");
            System.out.println("7. Mostrar municipios puente");
            System.out.println("8. Agregar nuevo municipio");
            System.out.println("9. Agregar nueva vía");
            System.out.println("0. Salir");

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    grafo.getMunicipios().values()
                            .forEach(m -> System.out.println(m.getId() + " - " + m.getNombre()));
                    break;

                case 2:
                    System.out.print("Municipio origen (id): ");
                    int origen = sc.nextInt();
                    Dijkstra.calcular(grafo, origen);
                    break;

                case 3:
                    System.out.print("Inicio BFS (id): ");
                    RecorridoBFS.recorrer(grafo, sc.nextInt());
                    break;

                case 4:
                    System.out.print("Inicio DFS (id): ");
                    RecorridoDFS.recorrer(grafo, sc.nextInt());
                    break;

                case 5:
                    MatrizAdyacencia.mostrar(grafo);
                    break;

                case 6:
                    if (Conectividad.esConexo(grafo))
                        System.out.println("El grafo es conexo.");
                    else
                        System.out.println("El grafo NO es conexo.");
                    break;

                case 7:
                    MunicipiosPuente.encontrarPuentes(grafo);
                    break;

                case 8:
                    System.out.print("Nuevo id: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine();
                    grafo.agregarMunicipio(id, nombre);
                    break;

                case 9:
                    System.out.print("Origen: ");
                    int o = sc.nextInt();
                    System.out.print("Destino: ");
                    int d = sc.nextInt();
                    System.out.print("Distancia: ");
                    double dist = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Estado (Bueno/Regular/Malo): ");
                    String est = sc.nextLine();
                    grafo.agregarVia(o, d, dist, est);
                    break;
            }

        } while (opcion != 0);

        sc.close();
    }
}