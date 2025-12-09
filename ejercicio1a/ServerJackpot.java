package ejercicio1a;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;

public class ServerJackpot {

    static final int[] COMBINACION_GANADORA = { 3, 15, 22, 28, 37 };
    static final int[] SOLES_GANADORES = { 2, 10 };

    public static void main(String[] args) throws IOException {

        int puerto = 5000;
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor UDP iniciado en el puerto: " + puerto);

        boolean sigue = true;

        while (sigue) {
            byte[] numeroRecibido = new byte[1024];
            DatagramPacket paqueteRecibir = new DatagramPacket(numeroRecibido, numeroRecibido.length);
            socket.receive(paqueteRecibir);

            String mensaje = new String(paqueteRecibir.getData(), 0, paqueteRecibir.getLength());
            System.out.println("Combinación recibida: " + mensaje);

            if (mensaje.trim().equals("0")) {
                sigue = false;
                System.out.println("Servidor finalizando...");
            } else {
                // PARTIMOS EL STRING COMPLETO DE NUMEROS Y SOLES
                String[] parteStrings = mensaje.trim().split("\\s+");

                // 5 números principales
                int[] numerosAComprobar = new int[5];
                for (int i = 0; i < 5; i++) {
                    numerosAComprobar[i] = Integer.parseInt(parteStrings[i]);
                }

                // 2 soles (posiciones 5 y 6 del array)
                int[] solesAComprobar = new int[2];
                for (int i = 0; i < 2; i++) {
                    solesAComprobar[i] = Integer.parseInt(parteStrings[5 + i]);
                }

                String resultadoComprobacion = comprobarCombinacion(numerosAComprobar, solesAComprobar);

                byte[] datosDeRespuesta = resultadoComprobacion.getBytes();
                DatagramPacket respuesta = new DatagramPacket(datosDeRespuesta, datosDeRespuesta.length,
                        paqueteRecibir.getAddress(), paqueteRecibir.getPort());
                socket.send(respuesta);
            }
        }
        socket.close();
    }

    private static String comprobarCombinacion(int[] numerosAComprobar, int[] solesAComprobar) {
        int aciertosNumeros = 0;
        for (int numero : numerosAComprobar) {
            for (int ganador : COMBINACION_GANADORA) {
                if (numero == ganador) {
                    aciertosNumeros++;
                    break;
                }
            }
        }

        int aciertosSoles = 0;
        for (int sol : solesAComprobar) {
            for (int ganadorSol : SOLES_GANADORES) {
                if (sol == ganadorSol) {
                    aciertosSoles++;
                    break;
                }
            }
        }

        String premio;

        if (aciertosNumeros == 5 && aciertosSoles == 2) {
            premio = "Premio gordo: 5 números y 2 soles acertados.";
        } else if (aciertosNumeros == 5 && aciertosSoles == 1) {
            premio = "Gran premio: 5 números y 1 sol acertados.";
        } else if (aciertosNumeros == 5) {
            premio = "Buen premio: 5 números acertados.";
        } else if (aciertosNumeros == 4 && aciertosSoles >= 1) {
            premio = "Premio medio: 4 números y " + aciertosSoles + " soles.";
        } else if (aciertosNumeros == 4) {
            premio = "4 números acertados.";
        } else if (aciertosNumeros == 3 && aciertosSoles >= 1) {
            premio = "3 números y " + aciertosSoles + " soles acertados.";
        } else if (aciertosNumeros == 3) {
            premio = "3 números acertados.";
        } else if (aciertosSoles == 2) {
            premio = "Sin números, pero 2 soles acertados.";
        } else if (aciertosSoles == 1) {
            premio = "Sin números, pero 1 sol acertado.";
        } else {
            premio = "No premiado. Números: " + aciertosNumeros +
                    ", soles: " + aciertosSoles + ".";
        }

        return premio;
    }
}
