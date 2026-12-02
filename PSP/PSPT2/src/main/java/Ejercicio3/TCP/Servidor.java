package Ejercicio3.TCP;

import Ejercicio3.modelo.Libro;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Servidor {

    static final List<Libro> LIBROS = new ArrayList<>();

    static void main() {

        LIBROS.add(new Libro("La desfachatez de las clases de Alberto", "Hecprooll", 2026, "Terror"));
        LIBROS.add(new Libro("El Taller: Última línea de defensa", "Pascual", 2024, "Bélico"));
        LIBROS.add(new Libro("La caída del CPD y otras fantasías", "Juanma", 2023, "Ciencia-Ficción"));
        LIBROS.add(new Libro("Jugadores del comunio: Edición RedBull", "Alberto", 2024, "Documentales"));

        ExecutorService pool = Executors.newCachedThreadPool();

        try (
                ServerSocket serverSocket = new ServerSocket(5000)
                ){

            while (true) {

                Socket cliente = serverSocket.accept();
                pool.execute(new AtenderCiente(cliente));

            }

        } catch (IOException e) {

            System.out.println("Error en el servidor: " + e.getMessage());

        } finally {

            pool.shutdown(); // Parar el pool cuando ya no haya más peticiones

        }

    }

}

class AtenderCiente implements Runnable {

    private final Socket cliente;

    public AtenderCiente(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {

        try (
                cliente;
                DataOutputStream out = new DataOutputStream(cliente.getOutputStream());
                DataInputStream in = new DataInputStream(cliente.getInputStream())
                ) {

            String peticion = "";

            while (!peticion.equalsIgnoreCase("salir")) {

                peticion = in.readUTF();

                switch (peticion) {

                    case "listar" -> {

                        listarLibros(out, in);

                    }

                    case "buscar" -> {

                        buscarLibro(out, in);

                    }

                    case "salir" -> {break;}

                    default -> {out.writeUTF("Opción NO válida!!"); continue;}

                }

            }

        } catch (IOException e) {

            System.out.println("Error mientras se atendía al cliente: " + e.getMessage());

        }

    }

    void listarLibros(DataOutputStream out, DataInputStream in) {

        try {

            out.writeUTF("ok"); // Hacerle saber al cliente que todo ha ido bien
            out.writeInt(Servidor.LIBROS.size()); // Enviarle la cantidad de libros que se van a enviar

            // Por cada objeto le envío el nombre al cliente
            for (Libro libro: Servidor.LIBROS) {

                out.writeUTF(libro.getTitulo());

            }

            out.flush();

        } catch (IOException e) {

            System.out.println("Error al listar los libros: " + e.getMessage());

        }

    }

    void buscarLibro(DataOutputStream out, DataInputStream in) {

        try {

            String titulo = in.readUTF(); // Recoger el titulo que nos manda el cliente para buscar el libro

            Libro encontrado = null;

            for (Libro libro: Servidor.LIBROS) {

                if (libro.getTitulo().equalsIgnoreCase(titulo)) {

                    encontrado = libro;
                    break;

                }

            }

            if (encontrado != null) {

                out.writeUTF("ok");
                out.writeInt(1); // Indicarle que solo se enviará UN libro, obviamente

                out.writeUTF("Título: " + encontrado.getTitulo());
                out.writeUTF("Autor: " + encontrado.getAutor());
                out.writeUTF("Publicado en: " + encontrado.getAnio());
                out.writeUTF("Género: " + encontrado.getCategoria());

            } else {

                error(out, "Libro NO encontrado!!");

            }

            out.flush();

        } catch (IOException e) {

            System.out.println("Error al buscar un libro: " + e.getMessage());

        }

    }

    void error(DataOutputStream out, String motivo) throws IOException {

        out.writeUTF("error");
        out.writeUTF(motivo);

    }
}
