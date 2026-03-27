package Ejercicio_1;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Estudiante {
    private int legajo;
    private String nombre;

    public Estudiante(int legajo, String nombre) {
        this.legajo = legajo;
        this.nombre = nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (o == null || getClass() != o.getClass()) return false;
        Estudiante that = (Estudiante) o;
        return legajo == that.legajo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(legajo);
    }

    @Override
    public String toString() {
        return "Estudiante [Legajo=" + legajo + ", Nombre=" + nombre + "]";
    }

    public static void main(String[] args) {
        // Probamos con un Set (que no permite duplicados)
        Set<Estudiante> alumnos = new HashSet<>();

        Estudiante e1 = new Estudiante(1001, "Martin");
        Estudiante e2 = new Estudiante(1001, "Martin Copia");

        alumnos.add(e1);
        alumnos.add(e2);

        System.out.println("Cantidad de alumnos en el sistema: " + alumnos.size());
        for (Estudiante e : alumnos) {
            System.out.println(e);
        }
    }
}