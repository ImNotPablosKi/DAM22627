package Ejercicio2Ej1UDP;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Cliente {

    static DatagramSocket socket;

    static void main() {
        try {

            Scanner sc = new Scanner(System.in);
            socket = new DatagramSocket(5321);

            enviarTexto("CONEXION");

            while (true){
                String resp = "";
                while (!resp.equals("T")) {
                    resp = recibirTexto();
                    if (!resp.equals("T") && !resp.equals("I")) System.out.println(resp);

                    if (resp.equals("I")){
                        Imagen img = recivirImagen();

                        System.out.println("Imagen: ["+ img.getNombre()+"] recivida");

                        Files.write(Path.of("src/main/java/Ejercicio2Ej1UDP/ImagenesCliente/"+img.getNombre()), img.getBytes());
                    }
                }

                System.out.print("> ");
                String op = sc.nextLine();
                enviarTexto(op);

                if (op.equals("0")) break;
            }


        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void enviarTexto(String texto){
        byte[] bytes = texto.getBytes();
        try {
            DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322);
            socket.send(packet);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String recibirTexto(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        try {
            socket.receive(packet);
            return new String(packet.getData()).trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static Imagen recivirImagen(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        try {
            socket.receive(packet);

            ByteArrayInputStream in = new ByteArrayInputStream(bytes);
            ObjectInputStream ino = new ObjectInputStream(in);
            in.close();

            return (Imagen) ino.readObject();

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
