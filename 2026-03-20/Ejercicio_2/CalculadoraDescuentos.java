package Ejercicio_2;

interface DescuentoStrategy {
    double aplicar(double total);
}

class Carrito {
    public double procesarCompra(double total, DescuentoStrategy estrategia) {
        return estrategia.aplicar(total);
    }
}

public class CalculadoraDescuentos {
    public static void main(String[] args) {
        Carrito carrito = new Carrito();
        double montoCompra = 1000.0;

        DescuentoStrategy promoEstudiante = t -> t * 0.85; // 15% de descuento
        DescuentoStrategy promoGeneral = t -> t * 0.95;    // 5% de descuento

        System.out.println("Total Estudiante UTN: $" + carrito.procesarCompra(montoCompra, promoEstudiante));
        System.out.println("Total Cliente General: $" + carrito.procesarCompra(montoCompra, promoGeneral));
    }
}