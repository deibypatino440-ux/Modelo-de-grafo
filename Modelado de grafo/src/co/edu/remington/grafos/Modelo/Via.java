package src.co.edu.remington.grafos.Modelo;

public class Via {

    private int destino;
    private double distancia;
    private String estado;

    public Via(int destino, double distancia, String estado) {
        this.destino = destino;
        this.distancia = distancia;
        this.estado = estado;
    }

    public int getDestino() {
        return destino;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getEstado() {
        return estado;
    }

    public double getDistanciaPenalizada() {
        if (estado.equalsIgnoreCase("Malo")) {
            return distancia * 1.5;
        } else if (estado.equalsIgnoreCase("Regular")) {
            return distancia * 1.2;
        }
        return distancia;
    }
}