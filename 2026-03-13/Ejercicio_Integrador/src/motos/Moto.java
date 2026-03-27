package motos;

import vehiculos.Vehiculo;

public class Moto extends Vehiculo {
    private int caballos;

    public Moto(String marca, String modelo, int anio, int caballos) {
        super(marca, modelo, anio);
        this.caballos = caballos;
    }

    @Override
    public double calcularConsumo() {
        return 3;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Moto " + getMarca() + " con " + caballos + " caballos de fuerza.");
    }
}