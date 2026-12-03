package Ejercicio2Ej1TCP;

import java.io.IOException;
import java.net.ServerSocket;

public class Servidor {
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(5322)){

            while (true){
                new Thread(new HiloCliente(serverSocket.accept())).start();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
