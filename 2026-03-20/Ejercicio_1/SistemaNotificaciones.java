package Ejercicio_1;
import java.util.ArrayList;
import java.util.List;

interface CanalNotificacion {
    void enviar(String mensaje);
}

class Email implements CanalNotificacion {
    @Override
    public void enviar(String m) { System.out.println("Email enviado: " + m); }
}

class SMS implements CanalNotificacion {
    @Override
    public void enviar(String m) { System.out.println("SMS enviado: " + m); }
}

class GestorNotificaciones {
    private List<CanalNotificacion> canales = new ArrayList<>();
    
    public void agregarCanal(CanalNotificacion c) { canales.add(c); }
    
    public void enviarATodos(String m) {
        for (CanalNotificacion canal : canales) {
            canal.enviar(m);
        }
    }
}

public class SistemaNotificaciones {
    public static void main(String[] args) {
        GestorNotificaciones gestor = new GestorNotificaciones();
        gestor.agregarCanal(new Email());
        gestor.agregarCanal(new SMS());
        
        gestor.enviarATodos("Aviso urgente: La clase de Java se extendió.");
    }
}