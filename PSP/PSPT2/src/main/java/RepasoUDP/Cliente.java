package RepasoUDP;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Cliente {
    static void main() {

        try (
                Scanner sc = new Scanner(System.in);
                DatagramSocket socket = new DatagramSocket()
                ){

            InetAddress ipServidor = InetAddress.getByName("localhost");
            int puertoServidor = 5234;
            String opc = "";

            while (!opc.equals("0")) {

                System.out.print("""
                        <><><><><><><><><><><>
                        1. Listar Pedidos
                        2. Buscar un Pedido
                        0. Salir
                        <><><><><><><><><><><>
                        > """);

                opc = sc.nextLine();

                switch (opc) {

                    case "1" -> {

                        enviar(socket, ipServidor, puertoServidor, "listar");
                        String respuesta = recibir(socket);
                        System.out.println(respuesta);

                    }

                    case "2" -> {

                        System.out.println("Qué producto? \n>");
                        String nombre = sc.nextLine();

                        // Primero enviar la petición que queremos y luego el nombre de lo que buscamos
                        enviar(socket, ipServidor, puertoServidor, "buscar");
                        enviar(socket, ipServidor, puertoServidor, nombre);

                        String respuesta = recibir(socket);
                        System.out.println(respuesta);

                    }

                    case "0" -> System.out.println("Saliendo...");

                    default -> System.out.println("Opción NO válida!!");

                }

            }

        } catch (IOException e) {

            System.out.println("Error el cliente UDP: " + e.getMessage());

        }

    }

    static void enviar(DatagramSocket socket, InetAddress ip, int puerto, String msg) throws IOException {

        byte[] datos = msg.getBytes();
        DatagramPacket paquete = new DatagramPacket(datos, datos.length, ip, puerto);
        socket.send(paquete);

    }

    static String recibir(DatagramSocket socket) throws IOException {

        byte[] buffer = new byte[1024];
        DatagramPacket paquete = new DatagramPacket(buffer, buffer.length);
        socket.receive(paquete);

        return new String(paquete.getData(), 0, getLength(paquete)).trim();

    }

    private static int getLength(DatagramPacket paquete) {
        return paquete.getLength();
    }
}
