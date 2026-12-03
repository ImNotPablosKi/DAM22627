package EstudioUDP;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Servidor {
    static DatagramSocket socket;

    public static void main(String[] args) {
        try {
            socket = new DatagramSocket(5322);
            while (true) {
                if (recivirTexto().equals("Conexion")) {

                    while (true) {
                        enviarTexto("<======== MENU =======>\n" +
                                "> 1 - Sumar\n" +
                                "> 2 - Restar\n" +
                                "> 0 - Salir");

                        enviarTexto("0");
                        String resp = recivirTexto();

                        if (resp.equals("0")) break;

                        switch (resp) {
                            case "1":
                                enviarTexto("Construye una lista, cualquier cosa que no sea un numero para terminar");
                                enviarTexto("L");

                                enviarTexto(String.valueOf(recivirLista().stream().mapToInt(value -> value).sum()));

                                break;
                            case "2":

                                enviarTexto("Numero 1");
                                enviarTexto("0");
                                int num1 = Integer.parseInt(recivirTexto());

                                enviarTexto("Numero 2");
                                enviarTexto("0");

                                int num2 = Integer.parseInt(recivirTexto());

                                enviarTexto(String.valueOf(num1 - num2));
                                break;
                            default:
                                enviarTexto("Opcion: "+resp+" no valida");
                        }
                    }
                }
            }
        } catch (SocketException e) {
            throw new RuntimeException(e);
        }
    }

    static void enviarTexto(String texto){
        byte[] bytes = texto.getBytes();
        try {
            socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String recivirTexto(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        try {

            socket.receive(packet);
            return new String(packet.getData()).trim();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static List<Integer> recivirLista(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        try {
            socket.receive(packet);

            ByteArrayInputStream in = new ByteArrayInputStream(bytes);
            ObjectInputStream ino = new ObjectInputStream(in);
            in.close();

            return (List<Integer>) ino.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
