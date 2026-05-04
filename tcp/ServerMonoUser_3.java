package tcp;

import java.net.*; // Clase que contiene o maneja los Sockets
import java.io.*;  // Clase para manejar los flujos de datos o streaming de datos

public class ServerMonoUser_3 {
    public static void main(String[] args) throws Exception {
        // Se crea un Socket de servidor que habilitará el puerto 9090 para allí atender al cliente
        ServerSocket SocketServidor = new ServerSocket(9090);
        System.out.println("Esperando a clientes...");

        // Espera a que haya una conexión de un cliente
        Socket Socket = SocketServidor.accept(); // retorna un socket object

        // Preparar Mensaje hacia el cliente
        // true = auto-flush
        PrintWriter FlujoSalida = new PrintWriter(Socket.getOutputStream(), true);
        FlujoSalida.println("Hola Cliente... soy el servidor, respondeme tecleando un mensaje...");

        // Obtener mensaje que entra al servidor
        BufferedReader FlujoEntrada = new BufferedReader(
            new InputStreamReader(Socket.getInputStream())
        );

        String ClientInput = FlujoEntrada.readLine(); // Pausa hasta que le llegue algo
        System.out.println("Mensaje recibido del cliente: " + ClientInput);

        // Cerrar flujos y sockets
        FlujoEntrada.close();
        FlujoSalida.close();
        Socket.close();
        SocketServidor.close();
    }
}
