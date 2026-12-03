package EstudioTCP;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {
    public static void main(String[] args) {

        try(ServerSocket socket = new ServerSocket(5322)) {

            while (true) {
                Socket cliente = socket.accept();
                new Thread(new HiloCliente(cliente)).start();
                System.out.println("Cliente aceptado, info: \n"+cliente.toString());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
