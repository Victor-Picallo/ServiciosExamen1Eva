package ejercicio3a;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class ClienteCasa {

    public static void main(String[] args) throws IOException {

        ArrayList<Casa> casas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        int nCasas = 4;

        for (int i = 0; i < nCasas; i++) {
            System.out.println("Casa numero: " + (i + 1) + ":");

            // Habitaciones
            int habitaciones;
            while (true) {
                System.out.println("Numero de habitaciones: ");
                String nHab = sc.nextLine().trim();
                habitaciones = Integer.parseInt(nHab);
                if (habitaciones > 0)
                    break;
                System.out.println("Numero de habitaciones no valido");
            }

            // Banos
            int banos;
            while (true) {
                System.out.println("Numero de banos: ");
                String nBan = sc.nextLine().trim();
                banos = Integer.parseInt(nBan);
                if (banos > 0)
                    break;
                System.out.println("Numero de banos no valido");

            }

            // Trastero
            boolean trastero;
            while (true) {
                System.out.println("Tiene trastero? (s/n): ");
                String tRespuesta = sc.nextLine().trim().toLowerCase();
                if (tRespuesta.equals("s")) {
                    trastero = true;
                    break;
                } else if (tRespuesta.equals("n")) {
                    trastero = false;
                    break;
                } else {
                    System.out.println("Respuesta no valida");
                }
            }
            casas.add(new Casa(habitaciones, banos, trastero));
        }

        sc.close();

        String server = "localhost";
        int puerto = 5000;

        try (
                Socket socket = new Socket(server, puerto);
                ObjectOutputStream oSalida = new ObjectOutputStream(socket.getOutputStream());
                DataInputStream dEntrada = new DataInputStream(socket.getInputStream());
            ) {
            // Enviar la lista de casas al servidor
            oSalida.writeObject(casas);
            oSalida.flush();

            // Valoracion de cada casa
            for (int i = 0; i < nCasas; i++) {
                String valoracion = dEntrada.readUTF();
                System.out.println(valoracion);
            }

            //Valor total de la suma de las casas
            String sumaTotal = dEntrada.readUTF();
            System.out.println(sumaTotal);

            // Total de casas valoradas
            String tValoradas = dEntrada.readUTF();
            System.out.println(tValoradas);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
