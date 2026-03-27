package camiones;

import vehiculos.Vehiculo;

public class Camion extends Vehiculo {
    private int ejes;

    public Camion(String marca, String modelo, int anio, int ejes) {
        super(marca, modelo, anio);
        this.ejes = ejes;
    }

    @Override
    public double calcularConsumo() {
        return 20;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Camion " + getMarca() + " con " + ejes + " ejes.");
    }
}