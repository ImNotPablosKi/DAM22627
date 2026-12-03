package Estudio2UDP;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Cliente {
    static DatagramSocket socket;

    static void main() {
        try {

            socket = new DatagramSocket(5321);

            mandarInfo(new Info(Info.Tipo.CONEXION));

            Scanner sc = new Scanner(System.in);

            while (true){
                Info info;
                while (true){

                    info = recibirInfo();
                    System.out.println(info.mensaje);

                    if (!info.getTipo().equals(Info.Tipo.MENSAJE)) break;

                }

                if (info.getTipo().equals(Info.Tipo.DESCONEXION)) break;

                System.out.print("> ");
                mandarTexto(sc.nextLine());
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void mandarInfo(Info info) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ObjectOutputStream outo = new ObjectOutputStream(out);
        outo.writeObject(info);

        byte[] bytes = out.toByteArray();

        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322));
    }

    static Info recibirInfo() throws IOException, ClassNotFoundException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        ByteArrayInputStream in = new ByteArrayInputStream(bytes);
        ObjectInputStream ino = new ObjectInputStream(in);

        return (Info) ino.readObject();
    }

    static void mandarTexto(String texto) throws IOException {
        byte[] bytes = texto.getBytes();

        socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322));
    }

    static String recibirTexto() throws IOException {
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        socket.receive(packet);

        return new String(packet.getData()).trim();
    }
}
