package ejercicio1a;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClienteJackpot {

    public static void main(String[] args) throws IOException {

        String server = "localhost";
        int puerto = 5000;

        DatagramSocket socket = new DatagramSocket();
        Scanner sc = new Scanner(System.in);

        boolean sigue = true;

        while (sigue) {
            System.out.println(
                    "Escribe tu combinacion de 5 numeros (entre 1 y 50 separados por espacios) (Para salir escibra '0')");
            String combinacion = sc.nextLine().trim();

            if (combinacion.equals("0")) {
                System.out.println("Cortando conexion...");
                sigue = false;
                break;
            }

            // NUMEROS
            String[] partesCombinacion = combinacion.split("\\s+");
            if (partesCombinacion.length != 5) {
                System.out.println("Debes introducir exactamente 5 (entre 1 y 50 y separados por espacios)");
                continue;
            }

            int[] numeros = new int[5];
            boolean nValido = true;
            for (int i = 0; i < 5; i++) {
                int n = Integer.parseInt(partesCombinacion[i]);
                if (n < 1 || n > 50) {
                    System.out.println("Numeros invalidos");
                    nValido = false;
                    break;
                }
                numeros[i] = n;
            }
            if (!nValido) {
                continue;
            }
            // SOLES
            System.out.println("Introduce 2 soles (entre 1 y 12 separados por espacios):");
            String lineaSoles = sc.nextLine().trim();

            String[] partesSoles = lineaSoles.split("\\s+");
            if (partesSoles.length != 2) {
                System.out.println("Debes introducir exactamente 2 soles separados por espacios.");
                continue;
            }

            int[] soles = new int[2];
            boolean solesValidos = true;
            for (int i = 0; i < 2; i++) {
                int s = Integer.parseInt(partesSoles[i]);
                if (s < 1 || s > 12) {
                    System.out.println("Soles inválidos (deben estar entre 1 y 12).");
                    solesValidos = false;
                    break;
                }
                soles[i] = s;
            }
            if (!solesValidos) {
                continue;
            }

            // Construir la cadena completa: 5 números + 2 soles
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 5; i++) {
                sb.append(numeros[i]).append(" ");
            }
            for (int i = 0; i < 2; i++) {
                sb.append(soles[i]).append(" ");
            }
            String combinacionCompleta = sb.toString().trim();

            // Enviar al servidor
            byte[] datos = combinacionCompleta.getBytes();
            DatagramPacket combinacionEnviada = new DatagramPacket(
                    datos, datos.length,
                    InetAddress.getByName(server), puerto);
            socket.send(combinacionEnviada);

            // Recibimos la respuesta
            byte[] datosRespuesta = new byte[1024];
            DatagramPacket respuestaCombinacion = new DatagramPacket(datosRespuesta, datosRespuesta.length);
            socket.receive(respuestaCombinacion);

            String respuesta = new String(
                    respuestaCombinacion.getData(),
                    0,
                    respuestaCombinacion.getLength());
            System.out.println("Resultado: " + respuesta);
        }
        socket.close();
        sc.close();
    }
}
