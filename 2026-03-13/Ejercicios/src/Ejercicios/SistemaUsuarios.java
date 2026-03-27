package Ejercicios;
import java.util.*;

public class SistemaUsuarios {
    public static void main(String[] args) {
        Map<Integer, String> usuarios = new HashMap<>();
        usuarios.put(101, "Martin");
        usuarios.put(102, "Facundo");

        int buscar = 101;
        if(usuarios.containsKey(buscar)) {
            System.out.println("Usuario encontrado: " + usuarios.get(buscar));
        }
    }
}