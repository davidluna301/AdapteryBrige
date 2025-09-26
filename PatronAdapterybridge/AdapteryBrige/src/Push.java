package src;

public class Push implements Canal {
    public void enviarMensaje(String mensaje) {
        System.out.println("🔔 Enviando Notificación Push: " + mensaje);
    }
}

