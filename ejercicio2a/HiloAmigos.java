package ejercicio2a;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.Socket;

public class HiloAmigos extends Thread {
    
    private DataInputStream fEntrada;
    private DataOutputStream fSalida;
    private Socket socket;

    public HiloAmigos(Socket s) throws IOException {
        this.socket = s;
        // se crean flujos de entrada y salida
        this.fEntrada = new DataInputStream(socket.getInputStream());
        this.fSalida = new DataOutputStream(socket.getOutputStream());
    }

    @Override
    public void run() {
        try {
            while (true) {
                // Leer los dos números enviados por el cliente
                int a = fEntrada.readInt();
                int b = fEntrada.readInt();
                
                System.out.println("COMUNICO CON: " + socket.toString());
                System.out.println("Recibido: " + a + " y " + b);

                if (esAmigo(a, b)) {
                    fSalida.writeUTF(a + " y " + b + " son amigos.");
                } else {
                    fSalida.writeUTF(a + " y " + b + " no son amigos.");
                }
            }
        } catch (EOFException e) {
            // El cliente ha cerrado la conexión
            System.out.println("Cliente desconectado.");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fSalida.close();
                fEntrada.close();
                socket.close();
                System.out.println("FIN CON: " + socket.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static int sumaDivisoresPropios(int n) {
        int suma = 0;
        // divisores propios: hasta n/2
        for (int i = 1; i <= n / 2; i++) { 
            if (n % i == 0) {
                suma += i;
            }
        }
        return suma;
    }

    private static boolean esAmigo(int a, int b) {
        int sumaA = sumaDivisoresPropios(a);
        int sumaB = sumaDivisoresPropios(b);
        return sumaA == b && sumaB == a;
    }
    
}
