package tcppractica2_1.tcp;

import java.net.*;
import java.io.*;

class ServerThread extends Thread {
    private Socket Socket = null;

    ServerThread(Socket ClienteSocket) {
        this.Socket = ClienteSocket;
    }

    public void run() {
        try {
            // Flujos de entrada y salida
            PrintWriter FlujoSalida = new PrintWriter(Socket.getOutputStream(), true);
            BufferedReader FlujoEntrada = new BufferedReader(new InputStreamReader(Socket.getInputStream()));

            // Preparar mensaje hacia el cliente
            FlujoSalida.println("Hola! Estas conectado al Servidor Multi-Hilos.");
            FlujoSalida.println("Este hilo fue creado exclusivamente para ti. Escribe un mensaje:");

            // Obtener mensaje que entra al servidor
            String mensaje = FlujoEntrada.readLine();
            System.out.println("El cliente [" + Socket.getInetAddress() + "] dijo: " + mensaje);

            // Cerra flujo de entrada
            FlujoEntrada.close();
            // Cerrar flujo de salida
            FlujoSalida.close();
            // Cerrar el socket servidor que llego como parametro en el constructor
            Socket.close();
        } catch (Exception e) {
            // Cachar el Error
            System.err.println("Error en el hilo de comunicacion: " + e.getMessage());
        }
    }
}
