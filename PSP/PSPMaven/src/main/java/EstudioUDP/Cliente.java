package EstudioUDP;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Cliente {
    static DatagramSocket socket;

    public static void main(String[] args) {
        try {
            socket = new DatagramSocket(5321);

            Scanner sc = new Scanner(System.in);

            enviarTexto("Conexion");

            System.out.println(recivirTexto());
            recivirTexto();

            String resp = "";

            while (true){
                String op = "";
                if (!resp.equals("L")) {
                    enviarTexto(op = sc.nextLine());
                } else {
                    List<Integer> numeros = new ArrayList<>();
                    do {
                        String num = sc.nextLine();

                        try {
                            numeros.add(Integer.parseInt(num));
                        } catch (NumberFormatException ignored) {}
                    } while ((sc.hasNextInt()));
                    sc.nextLine();
                    System.out.println("Lista: "+numeros);
                    enviarLista(numeros);
                }

                if (op.equals("0")) break;

                resp = "";

                while (!resp.equals("0") && !resp.equals("L")){
                    resp = recivirTexto();
                    if (!resp.equals("0") && !resp.equals("L")){
                        System.out.println(resp);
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
            socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String recivirTexto(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);

        try {
            socket.receive(packet);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return new String(packet.getData()).trim();
    }

    static void enviarLista(List<Integer> lista){
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            ObjectOutputStream outo = new ObjectOutputStream(out);
            outo.writeObject(lista);
            out.close();

            byte[] bytes = out.toByteArray();
            socket.send(new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5322));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
