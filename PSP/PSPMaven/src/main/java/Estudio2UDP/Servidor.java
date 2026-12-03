package Estudio2UDP;

import java.io.*;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

    static DatagramSocket socket;

    static void main() {
        try {

            socket = new DatagramSocket(5322);
            while (true) {
                if (recibirInfo().getTipo().equals(Info.Tipo.CONEXION)) {
                    while (true) {
                        mandarInfo(new Info("1 - Saludar\n2 - Sumar\n0 - Salir", Info.Tipo.FIN_MENSAJE));

                        String op = recibirTexto();

                        switch (op) {
                            case "1":
                                mandarInfo(new Info("ola 👋", Info.Tipo.MENSAJE));
                                break;
                            case "2":
                                mandarInfo(new Info("Dame numeros", Info.Tipo.FIN_MENSAJE));
                                List<Integer> nums = new ArrayList<>();
                                while (true) {
                                    String num = recibirTexto();
                                    try {
                                        nums.add(Integer.parseInt(num));
                                    } catch (NumberFormatException e) {
                                        break;
                                    }
                                    mandarInfo(new Info("Lista: " + nums, Info.Tipo.FIN_MENSAJE));
                                }
                                mandarInfo(new Info("Resultado: "+nums.stream().mapToInt(a -> a).sum(), Info.Tipo.MENSAJE));
                                break;
                            case "0":
                                mandarInfo(new Info("Se acabó", Info.Tipo.DESCONEXION));
                                break;
                            default:
                                mandarInfo(new Info("Opción inválida", Info.Tipo.MENSAJE));
                        }

                        if (op.equals("0")) break;
                    }
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void mandarTexto(String texto) throws IOException {
        byte[] bytes = texto.getBytes();

        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321));
    }

    static String recibirTexto() throws IOException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        return new String(packet.getData()).trim();
    }

    static void mandarInfo(Info info) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream outo = new ObjectOutputStream(out);
        outo.writeObject(info);

        byte[] bytes = out.toByteArray();

        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321));
    }

    static Info recibirInfo() throws IOException, ClassNotFoundException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        ObjectInputStream ino = new ObjectInputStream(in);

        return (Info) ino.readObject();
    }
}
