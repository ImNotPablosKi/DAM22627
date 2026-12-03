package Ejercicio2Ej1TCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());

            Scanner sc = new Scanner(System.in);

            while (true){
                String resp = "";
                while (!resp.equals("T")){
                    resp = in.nextLine();
                    if (!resp.equals("T") && !resp.equals("I")) System.out.println(resp);

                    if (resp.equals("I")){

                        Imagen imagen = (Imagen) ino.readObject();
                        System.out.println("Imagen ["+imagen.getNombre()+"] descargada");

                        Files.write(Path.of("src/main/java/Ejercicio2Ej1TCP/ImagenesCliente/"+imagen.getNombre()), imagen.getBytes());

                    }
                }

                System.out.print("> ");
                String op = sc.nextLine();
                out.println(op);

                if (op.equals("0")) break;
            }

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
