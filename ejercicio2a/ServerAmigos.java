package ejercicio2a;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ServerAmigos {

    public static void iniciarServidor() {
        int puerto = 5000;
        try (ServerSocket server = new ServerSocket(puerto)) {
            System.out.println("Servidor iniciado en el puerto: " + puerto);
            while (true) {
                Socket cliente = server.accept();
                System.out.println("Se ha conectado un cliente");
                HiloAmigos hilo = new HiloAmigos(cliente);
                hilo.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        iniciarServidor();
    }
}