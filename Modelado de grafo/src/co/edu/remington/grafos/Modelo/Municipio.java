package src.co.edu.remington.grafos.Modelo;

import java.util.ArrayList;
import java.util.List;

public class Municipio {

    private int id;
    private String nombre;
    private List<Via> vias;

    public Municipio(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.vias = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Via> getVias() {
        return vias;
    }

    public void agregarVia(Via via) {
        vias.add(via);
    }
}