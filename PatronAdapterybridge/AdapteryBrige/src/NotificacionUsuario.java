package src;

public class NotificacionUsuario extends Notificacion {
    public NotificacionUsuario(Canal canal) {
        super(canal);
    }

    @Override
    public void enviar(String mensaje) {
        canal.enviarMensaje(mensaje);
    }
}

