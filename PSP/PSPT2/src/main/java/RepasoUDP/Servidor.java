package RepasoUDP;

import RepasoUDP.modelo.Pedido;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

    static final List<Pedido> PEDIDOS = new ArrayList<>();

    static void main() {

        PEDIDOS.add(new Pedido(1, "Producto 1", 67));
        PEDIDOS.add(new Pedido(2, "Producto 2", 1200));
        PEDIDOS.add(new Pedido(3, "Producto 3", 500));

        try (
                DatagramSocket socket = new DatagramSocket(5234)
                ){

            System.out.println("Servidor UDP escuchando en: " + socket.getLocalPort());

            while (true) {

                byte[] buffer = new byte[1024]; // Crearse los bytes del mensaje a recibir
                DatagramPacket recibido = new DatagramPacket(buffer, buffer.length); // Crear el paquete con el contenido y longitud
                socket.receive(recibido); // Recoger el paquete

                String comando = new String(recibido.getData(), 0, recibido.getLength()).trim();

                InetAddress ipCliente = recibido.getAddress();
                int puertoCliente = recibido.getPort();
                String respuesta = "";

                switch (comando.toLowerCase()) {

                    case "listar" -> {

                        if (PEDIDOS.isEmpty()) {

                            respuesta = "NO hay pedidos para mostrar!!";

                        } else {

                            StringBuilder sb = new StringBuilder();
                            for (Pedido p: PEDIDOS) {

                                sb.append(p).append("\n");

                            }

                            respuesta = sb.toString();

                        }

                    }

                    case "buscar" -> {

                        byte[] bufferNombre = new byte[1024];
                        DatagramPacket paqNombre = new DatagramPacket(bufferNombre, bufferNombre.length);
                        socket.receive(paqNombre);

                        String nombre = new String(paqNombre.getData(), 0, paqNombre.getLength()).trim();

                        Pedido encontrado = null;
                        for (Pedido p: PEDIDOS) {

                            if (p.getPrdoucto().equalsIgnoreCase(nombre)) {

                                encontrado = p;
                                break;

                            }

                        }

                        if (encontrado != null) {

                            respuesta = "Pedido ENCONTRADO! - " + encontrado;

                        } else {

                            respuesta = "El pedido que buscas NO existe!!";

                        }

                    }

                    default -> respuesta = "Opción NO válida!!";

                }

                byte[] bufferSalida = respuesta.getBytes(); // Crear los bytes del mensaje a partir de la respuesta que queremos enviar
                DatagramPacket paqRespuesta = new DatagramPacket(
                        bufferSalida, // Indicar bytes
                        bufferSalida.length, // Indicar longitud del paquete
                        ipCliente, // A quien se lo queremos enviar
                        puertoCliente // Por donde lo vamos a enviar
                );

                socket.send(paqRespuesta); // Enviar paquete completo

            }

        } catch (IOException e) {

            System.out.println("Error en el server UDP: " + e.getMessage());

        }

    }

}
