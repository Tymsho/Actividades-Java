package vehiculos;

public abstract class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    
    private static int contadorVehiculos = 0;

    public Vehiculo(String marca, String modelo, int anio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        contadorVehiculos++;
    }

    public abstract double calcularConsumo();
    public abstract void mostrarInfo();

    public static int getContador() {
        return contadorVehiculos;
    }

    public String getMarca() { return marca; }
}   