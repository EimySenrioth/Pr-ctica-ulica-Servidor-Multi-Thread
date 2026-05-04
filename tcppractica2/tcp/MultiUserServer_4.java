package tcppractica2.tcp;

import java.net.*;
import java.io.*;

public class MultiUserServer_4 {
    public static void main(String[] args) {
        int puerto = 9090;
        try (ServerSocket servidor = new ServerSocket(puerto)) {
            // Se crea el socket servidor
            System.out.println("--- SERVIDOR MULTI-USUARIO (SECUENCIAL) ---");
            System.out.println("Esperando conexiones en el puerto " + puerto + "...");

            // Ciclo infinito para atender clientes uno tras otro
            while (true) {
                // Espera la conexión de un cliente
                Socket cliente = servidor.accept();
                System.out.println("=> Cliente conectado desde: " + cliente.getInetAddress());

                // Flujos de comunicación
                PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true);
                BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));

                // Enviar bienvenida
                salida.println("Hola! Estas conectado al Servidor MultiUser_4.");
                salida.println("Escribe algo y presiona Enter para finalizar tu sesion...");

                // Leer respuesta del cliente
                String mensaje = entrada.readLine();
                System.out.println("El cliente dijo: " + mensaje);

                // Cerrar flujos del cliente actual
                entrada.close();
                salida.close();
                cliente.close();

                System.out.println("Sesion terminada. Esperando al siguiente cliente...\n");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
