package src;

public class SMS implements Canal {
    public void enviarMensaje(String mensaje) {
        System.out.println("📱 Enviando SMS: " + mensaje);
    }
}

