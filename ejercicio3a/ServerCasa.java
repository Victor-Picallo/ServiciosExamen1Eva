package ejercicio3a;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class ServerCasa {

    public static void main(String[] args) throws IOException {

        int puerto = 5000;

        ServerSocket server = new ServerSocket(puerto);
        Scanner sc = new Scanner(System.in);

        System.out.println("Servidor iniciado en el puerto: " + puerto);

        Socket cliente = server.accept();
        System.out.println("Se ha conectado el cliente");

        ObjectInputStream oEntrada = new ObjectInputStream(cliente.getInputStream());
        DataOutputStream dSalida = new DataOutputStream(cliente.getOutputStream());

        try {
            @SuppressWarnings("unchecked")
            ArrayList<Casa> casas = (ArrayList<Casa>) oEntrada.readObject();

            int totalCasas = casas.size();
            int sumaTotal = 0;

            for (Casa c : casas) {
                //Valorar cada casa
                String valor = valorarCasa(c);
                //Extraemos el valor de la valoracion individual de cada casa para la suma total
                String[] partes = valor.split(" ");
                int valorIndividual = Integer.parseInt(partes[partes.length - 2]);
                sumaTotal += valorIndividual;
                //Enviar valoracion al cliente
                dSalida.writeUTF(valor);
            }
            //Casas totales valoradas
            dSalida.writeUTF("Total de casas valoradas: " + totalCasas);
            //Valor total de la suma de las casas)
            dSalida.writeUTF("Valor total de la suma de las casas: " + sumaTotal + " EUR");


        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        oEntrada.close();
        dSalida.close();
        cliente.close();
        server.close();
        sc.close();
    }

    private static String valorarCasa(Casa c) {
        int habitaciones = c.getnHabitaciones();
        int banos = c.getnBanos();
        boolean trastero = c.istTrastero();

        int precio = 75 * habitaciones + 50 * banos;
        if (trastero) {
            precio += 100;
        }

        String txtTrastero;
        if (trastero) {
            txtTrastero = "con trastero";
        } else {
            txtTrastero = "sin trastero";
        }

        return "El alquiler de la casa con " +
                habitaciones + " habitaciones, " +
                banos + " baño(s) y " + txtTrastero +
                " vale: " + precio + " EUR";
    }

}
