package ejercicio2a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class ClienteAmigos {

    public static void main(String[] args) throws IOException {

        String servidor = "localhost";
        int puerto = 5000;

        try (Socket socket = new Socket(servidor, puerto);
                DataInputStream mEntrada = new DataInputStream(socket.getInputStream());
                DataOutputStream mSalida = new DataOutputStream(socket.getOutputStream());
                Scanner sc = new Scanner(System.in);) {
            System.out.println("Conectado al servido: " + servidor + " en el puerto: " + puerto);

            boolean sigue = true;
            while (sigue) {
                // Pedimos y validamos el primer numero
                int a;
                while (true) {
                    System.out.print("Introduce el primer numero (entero positivo): ");

                    // lee como String para que no pete al escribir letras
                    String linea = sc.next().trim();
                    try {
                        a = Integer.parseInt(linea);
                        if (a <= 0) {
                            System.out.println("El numero debe ser entero positivo!!");
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Debes introducir un numero entero!! (Deja de fozar oh)");
                    }
                }
                // Pedimos y validamos el segundo numero
                int b;
                while (true) {
                    System.out.print("Introduce el segundo numero (entero positivo): ");

                    // lee como String para que no pete al escribir letras
                    String linea = sc.next().trim();
                    try {
                        b = Integer.parseInt(linea);
                        if (b <= 0) {
                            System.out.println("El numero debe ser entero positivo!!");
                            continue;
                        }
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Debes introducir un numero entero!! (Deja de fozar oh)");
                    }
                }
                // Enviamos al servidor
                mSalida.writeInt(a);
                mSalida.writeInt(b);

                // Recibimos la respuesta del servidor
                String respuesta = mEntrada.readUTF();
                System.out.println("Respuesta del servidor: " + respuesta);

                // Preguntamos si quiere repetir
                System.out.print("Quieres repetir? (s/n): ");
                String opcion = sc.next().trim().toLowerCase();
                if (!opcion.equals("s")) {
                    sigue = false;
                }
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
