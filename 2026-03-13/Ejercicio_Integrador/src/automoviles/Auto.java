package automoviles;

import vehiculos.Vehiculo;

public class Auto extends Vehiculo {
    private int puertas;

    public Auto(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio);
        this.puertas = puertas;
    }

    @Override
    public double calcularConsumo() {
        return 7.5;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Auto " + getMarca() + " con " + puertas + " puertas.");
    }
}