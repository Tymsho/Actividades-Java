package Ejercicios;
import java.util.*;

public class FiltroNumeros {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(Arrays.asList(10, 25, 8, 33, 5));
        numeros.removeIf(n -> n < 10); // Borra menores a 10
        System.out.println("Filtrados: " + numeros);
    }
}
