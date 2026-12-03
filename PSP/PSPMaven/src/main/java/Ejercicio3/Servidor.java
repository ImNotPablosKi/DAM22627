package Ejercicio3;

import java.io.IOException;
import java.net.ServerSocket;

public class Servidor {
    public static void main(String[] args) {
        try (ServerSocket socket = new ServerSocket(5322)){

            while (true){
                new Thread(new HiloCliente(socket.accept())).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
