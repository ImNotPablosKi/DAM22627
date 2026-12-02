package Ejercicio3.UDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class ClienteUDP {

    public static void main(String[] args) {
        // 1. Abrimos el buzón del cliente (sin puerto fijo) y el Scanner
        try (
                DatagramSocket socket = new DatagramSocket();
                Scanner sc = new Scanner(System.in)
        ) {
            InetAddress ipServidor = InetAddress.getByName("localhost");
            int puertoServidor = 5000;
            String opc = "";

            while (!opc.equals("0")) {
                System.out.print("""
                        ==========================
                        1. Listar Libros
                        2. Buscar Libro por título
                        0. Salir
                        ==========================
                        > """);
                opc = sc.nextLine().trim();

                switch (opc) {
                    case "1":
                        String respuestaLista = enviarYRecibir(socket, ipServidor, puertoServidor, "LISTAR");
                        System.out.println("\n" + respuestaLista);
                        break;

                    case "2":
                        System.out.print("Introduce el título del libro: ");
                        String titulo = sc.nextLine().trim();
                        String respuestaLibro = enviarYRecibir(socket, ipServidor, puertoServidor, "BUSCAR;" + titulo);
                        System.out.println("\n" + respuestaLibro + "\n");
                        break;

                    case "0":
                        System.out.println("Saliendo del cliente UDP...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                        break;
                }
            }

        } catch (IOException e) {
            System.out.println("Error en el cliente UDP: " + e.getMessage());
        }
    }

    // Método auxiliar que encapsula el envío y la recepción del datagrama
    private static String enviarYRecibir(DatagramSocket socket, InetAddress ip, int puerto, String mensaje) throws IOException {
        // 1. Convertir texto a bytes y enviar datagrama
        byte[] datosEnvio = mensaje.getBytes();
        DatagramPacket paqueteEnvio = new DatagramPacket(datosEnvio, datosEnvio.length, ip, puerto);
        socket.send(paqueteEnvio);

        // 2. Preparar sobre vacío y esperar respuesta del servidor
        byte[] bufferRespuesta = new byte[2048];
        DatagramPacket paqueteRespuesta = new DatagramPacket(bufferRespuesta, bufferRespuesta.length);
        socket.receive(paqueteRespuesta);

        // 3. Convertir solo los bytes recibidos (0 a getLength()) a String
        return new String(paqueteRespuesta.getData(), 0, paqueteRespuesta.getLength());
    }
}
