package src;

public class Email implements Canal {
    public void enviarMensaje(String mensaje) {
        System.out.println("📧 Enviando Email: " + mensaje);
    }
}

