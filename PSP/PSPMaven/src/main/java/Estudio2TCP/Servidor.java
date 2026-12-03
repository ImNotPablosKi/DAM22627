package Estudio2TCP;


import java.net.ServerSocket;

public class Servidor {

    static void main() {
        try (ServerSocket socket = new ServerSocket(5322)) {

            while (true){
                new Thread(new ClienteHilo(socket.accept())).start();
                System.out.println("Conexion");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }


    }
}
