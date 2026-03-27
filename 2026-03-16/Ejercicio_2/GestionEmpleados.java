package Ejercicio_2;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Empleado {
    String nombre;
    double salario;

    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    @Override
    public String toString() {
        return nombre + " ($" + salario + ")";
    }
}

public class GestionEmpleados {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Martin", 50000));
        empleados.add(new Empleado("Ana", 75000));
        empleados.add(new Empleado("Pedro", 40000));
        empleados.add(new Empleado("Lucía", 90000));

        System.out.println("--- Empleados con sueldo mayor a 60k ---");
        
        List<Empleado> bienPagados = empleados.stream()
            .filter(e -> e.salario > 60000)
            .collect(Collectors.toList());

        bienPagados.forEach(System.out::println);

        List<String> nombresMayuscula = empleados.stream()
            .map(e -> e.nombre.toUpperCase())
            .collect(Collectors.toList());

        System.out.println("\nNombres en mayúsculas: " + nombresMayuscula);
    }
}