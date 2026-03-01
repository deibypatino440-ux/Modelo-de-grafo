package src.co.edu.remington.grafos.Modelo;

import co.edu.remington.grafos.modelo.Municipio;
import co.edu.remington.grafos.modelo.Via;
import java.util.HashMap;
import java.util.Map;

public class GrafoCasanare {

    private Map<Integer, Municipio> municipios; 

    public GrafoCasanare() {
        municipios = new HashMap<>();
    }

    public void agregarMunicipio(int id, String nombre) {
        municipios.put(id, new Municipio(id, nombre));
    }

    public void agregarVia(int origen, int destino, double distancia, String estado) {

        Municipio mOrigen = municipios.get(origen);
        Municipio mDestino = municipios.get(destino);

        if (mOrigen != null && mDestino != null) {
            mOrigen.agregarVia(new Via(destino, distancia, estado));
            mDestino.agregarVia(new Via(origen, distancia, estado)); // no dirigido
        }
    }

    public Map<Integer, Municipio> getMunicipios() {
        return municipios;
    }
}