package Ejercicio_3;

interface Autenticador {
    boolean validar(String credenciales);
}

class AuthPassword implements Autenticador {
    public boolean validar(String c) { return "admin123".equals(c); }
}

class AuthBiometrica implements Autenticador {
    public boolean validar(String c) { return c.contains("huella_valida"); }
}

public class SistemaAutenticacion {
    public static void main(String[] args) {
        Autenticador metodo = new AuthPassword();
        System.out.println("Login con clave: " + metodo.validar("admin123"));

        metodo = new AuthBiometrica();
        System.out.println("Login biométrico: " + metodo.validar("huella_valida_usuario_01"));
    }
}