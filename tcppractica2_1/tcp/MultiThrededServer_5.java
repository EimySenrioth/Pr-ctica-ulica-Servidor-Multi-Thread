package tcppractica2_1.tcp;

import java.net.*;


public class MultiThrededServer_5 {
    public static void main(String[] args) {
        int puerto = 9090;
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            System.out.println("--- SERVIDOR MULTI-HILOS (CONCURRENTE) ---");
            System.out.println("Esperando conexiones simultaneas en el puerto " + puerto + "...");

            while (true) {
                // El servidor principal solo se encarga de aceptar la conexion
                Socket cliente = servidor.accept();
                System.out.println("=> Nuevo cliente detectado: " + cliente.getInetAddress());
                System.out.println("=> Creando y lanzando un nuevo hilo para atenderlo...");

                // Delegamos la atención de este cliente a un nuevo hilo
                ServerThread hilo = new ServerThread(cliente);
                hilo.start();
            }
        } catch (Exception e) {
            System.err.println("Error en el servidor principal: " + e.getMessage());
        }
    }
}
