package src;

public class ExternoAdapter implements Canal {
    private ServicioExternoNotificaciones externo;

    public ExternoAdapter(ServicioExternoNotificaciones externo) {
        this.externo = externo;
    }

    @Override
    public void enviarMensaje(String mensaje) {
        externo.sendExternal(mensaje);
    }
}
