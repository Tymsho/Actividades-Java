package Ejercicios;

enum Prioridad { BAJA, MEDIA, ALTA }

public class GestionEventos {
    public static void main(String[] args) {
        Prioridad p = Prioridad.ALTA;
        System.out.println("La prioridad del evento es: " + p);
    }
}