package src;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n=== Sistema de Notificaciones ===");
            System.out.println("1. Notificacion por Email");
            System.out.println("2. Notificacion por SMS");
            System.out.println("3. Notificacion por Push");
            System.out.println("4. Notificacion con Servicio Externo (Adapter)");
            System.out.println("0. Salir");
            System.out.print("Seleccione opcion: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            if (opcion != 0) {
                System.out.print("Escriba el mensaje: ");
                String mensaje = sc.nextLine();

                Notificacion noti = null;

                switch (opcion) {
                    case 1:
                        noti = new NotificacionUsuario(new Email());
                        break;
                    case 2:
                        noti = new NotificacionUsuario(new SMS());
                        break;
                    case 3:
                        noti = new NotificacionUsuario(new Push());
                        break;
                    case 4:
                        noti = new NotificacionUsuario(new ExternoAdapter(new ServicioExternoNotificaciones()));
                        break;
                    default:
                        System.out.println("Opción inválida.");
                }

                if (noti != null) {
                    noti.enviar(mensaje);
                }
            }

        } while (opcion != 0);

        System.out.println("👋 Saliendo del sistema...");
        sc.close();
    }
}


