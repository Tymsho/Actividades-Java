import vehiculos.Vehiculo;
import automoviles.Auto;
import camiones.Camion;
import motos.Moto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new Auto("Toyota", "Corolla", 2022, 4));
        flota.add(new Camion("Scania", "R450", 2020, 6));
        flota.add(new Moto("Honda", "CB500", 2023, 47));

        System.out.println("--- Reporte de Flota ---");
        for (Vehiculo v : flota) {
            v.mostrarInfo();
            System.out.println("Consumo estimado: " + v.calcularConsumo() + " L/100km");
            System.out.println("-----------------------");
        }

        System.out.println("Total de vehiculos registrados: " + Vehiculo.getContador());
    }
}