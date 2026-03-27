package Ejercicio_4;

interface Bonificable { double calcularBono(); }
interface Imponible { double calcularImpuesto(); }

class EmpleadoIT implements Bonificable, Imponible {
    private String nombre;
    private double sueldoBase;

    public EmpleadoIT(String n, double s) {
        this.nombre = n;
        this.sueldoBase = s;
    }

    @Override
    public double calcularBono() { return sueldoBase * 0.20; }

    @Override
    public double calcularImpuesto() { return sueldoBase * 0.15; }

    public void imprimirRecibo() {
        double neto = sueldoBase + calcularBono() - calcularImpuesto();
        System.out.println("Empleado: " + nombre + " | Sueldo Neto Final: $" + neto);
    }
}

public class GestorEmpleadosMejorado {
    public static void main(String[] args) {
        EmpleadoIT dev = new EmpleadoIT("Martín", 150000.0);
        dev.imprimirRecibo();
    }
}