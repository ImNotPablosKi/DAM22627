package Ejercicio3.UDP;

import Ejercicio3.modelo.Libro;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class ServidorUDP {

    static final List<Libro> LIBROS = new ArrayList<>();

    public static void main(String[] args) {
        LIBROS.add(new Libro("La desfachatez de las clases de Alberto", "Hecprooll", 2026, "Terror"));
        LIBROS.add(new Libro("El Taller: Última línea de defensa", "Pascual", 2024, "Bélico"));
        LIBROS.add(new Libro("La caída del CPD y otras fantasías", "Juanma", 2023, "Ciencia-Ficción"));
        LIBROS.add(new Libro("Jugadores del comunio: Edición RedBull", "Alberto", 2024, "Documentales"));

        // 1. Abrimos el buzón del servidor en un puerto fijo (5000)
        try (DatagramSocket socket = new DatagramSocket(5000)) {
            System.out.println("Servidor UDP de libros escuchando en puerto 5000...");

            while (true) {
                // 2. Preparamos un sobre vacío (buffer limpio en cada vuelta)
                byte[] bufferEntrada = new byte[2048];
                DatagramPacket paqueteRecibido = new DatagramPacket(bufferEntrada, bufferEntrada.length);

                // 3. Esperamos a que llegue un datagrama (se bloquea aquí)
                socket.receive(paqueteRecibido);

                // 4. Extraemos el texto usando getLength() para no leer bytes basura del array
                String mensaje = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength()).trim();
                System.out.println("Petición recibida de " + paqueteRecibido.getAddress() + ": " + mensaje);

                // 5. Procesamos la petición y preparamos el texto de respuesta
                String textoRespuesta = procesarPeticion(mensaje);

                // 6. Miramos el remite (IP y puerto de quien envió la carta) y respondemos
                byte[] bufferSalida = textoRespuesta.getBytes();
                InetAddress ipCliente = paqueteRecibido.getAddress();
                int puertoCliente = paqueteRecibido.getPort();

                DatagramPacket paqueteRespuesta = new DatagramPacket(
                        bufferSalida, bufferSalida.length, ipCliente, puertoCliente
                );
                socket.send(paqueteRespuesta);
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor UDP: " + e.getMessage());
        }
    }

    private static String procesarPeticion(String mensaje) {
        // Dividimos por ";" en máximo 2 trozos (Comando y Parámetro)
        String[] partes = mensaje.split(";", 2);
        String comando = partes[0].toUpperCase();

        switch (comando) {
            case "LISTAR":
                StringBuilder sb = new StringBuilder("=== CATÁLOGO DE LIBROS ===\n");
                for (Libro l : LIBROS) {
                    sb.append("- ").append(l.getTitulo()).append("\n");
                }
                return sb.toString();

            case "BUSCAR":
                if (partes.length < 2 || partes[1].isBlank()) {
                    return "ERROR: Debes indicar el título a buscar.";
                }
                String tituloBuscado = partes[1].trim();

                for (Libro l : LIBROS) {
                    if (l.getTitulo().equalsIgnoreCase(tituloBuscado)) {
                        return "LIBRO ENCONTRADO:\n" +
                                "Título: " + l.getTitulo() + "\n" +
                                "Autor: " + l.getAutor() + "\n" +
                                "Año: " + l.getAnio() + "\n" +
                                "Categoría: " + l.getCategoria();
                    }
                }
                return "ERROR: No existe ningún libro con el título '" + tituloBuscado + "'.";

            default:
                return "ERROR: Comando no reconocido.";
        }
    }
}
