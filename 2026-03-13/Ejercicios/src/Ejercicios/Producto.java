package Ejercicios;
import java.util.*;

public class Producto {
    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public static void main(String[] args) {
        List<Producto> lista = new ArrayList<>(Arrays.asList(
            new Producto("Monitor", 500), new Producto("Mouse", 50), new Producto("Teclado", 100)
        ));
        lista.sort(Comparator.comparingDouble(p -> p.precio)); // Ordena por precio
        lista.forEach(p -> System.out.println(p.nombre + " - $" + p.precio));
    }
}