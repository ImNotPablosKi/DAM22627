package RepasoTCP;

import RepasoTCP.modelo.Pedido;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static RepasoTCP.Servidor.PEDIDOS;

public class Servidor {

    static final List<Pedido> PEDIDOS = new ArrayList<>();

    static void main() {

        PEDIDOS.add(new Pedido(01, "Producto 1", 67));
        PEDIDOS.add(new Pedido(02, "Producto 2", 1200));
        PEDIDOS.add(new Pedido(03, "Producto 3", 500));

        ExecutorService pool = Executors.newCachedThreadPool();

        try (
                ServerSocket serverSocket = new ServerSocket(5000);
                ) {

            System.out.println("Servidor escuchando en: " + serverSocket.getLocalPort());

            while (true) {

                Socket cliente = serverSocket.accept();
                pool.execute(new AtenderCliente(cliente));

            }

        } catch (IOException e) {

            System.out.println("Error en el servidor: " + e.getMessage());

        } finally {

            pool.shutdown();

        }

    }
}

class AtenderCliente implements Runnable {

    private final Socket cliente;

    public AtenderCliente(Socket cliente) {
        this.cliente = cliente;
    }

    @Override
    public void run() {

        try (
                cliente;
                ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(cliente.getInputStream())
                ){

            String peticion = "";

            while (!peticion.equals("salir")) {

                peticion = in.readUTF();

                switch (peticion) {

                    case "listar" -> {

                        listarPedidos(out);

                    }

                    case "buscar" -> {

                        buscarPedido(out, in);

                    }

                    case "salir" -> {break;}

                }

            }

        } catch (IOException e) {

            System.out.println("Error al atender al cliente: " + e.getMessage());

        }

    }

    void listarPedidos(ObjectOutputStream out) {

        try {

            if (PEDIDOS.isEmpty()) {

                error(out, "NO hay pedidos para mostrar!!");

            } else {

                out.writeUTF("ok");
                out.writeObject(PEDIDOS);

            }

            out.flush();

        } catch (IOException e) {

            System.out.println("Error al listar: " + e.getMessage());

        }

    }

    void buscarPedido(ObjectOutputStream out, ObjectInputStream in) {

        try {

            String nombre = in.readUTF();

            Pedido encontrado = null;

            for (Pedido p: PEDIDOS) {

                if (p.getPrdoucto().equalsIgnoreCase(nombre)) {

                    encontrado = p;
                    break;

                }

            }

            if (encontrado != null) {

                out.writeUTF("ok");
                out.writeObject(encontrado);

            } else {

                error(out, "El pedido que buscas NO existe!!");

            }

            out.flush();

        } catch (IOException e) {

            System.out.println("Error durante la búsqueda: " + e.getMessage());

        }

    }

    void error(ObjectOutputStream out, String motivo) throws IOException {

        out.writeUTF("error");
        out.writeUTF(motivo);

    }
}