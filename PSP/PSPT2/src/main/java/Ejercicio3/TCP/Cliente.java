package Ejercicio3.TCP;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static void main() {

        Scanner sc = new Scanner(System.in); // Para leer directamente por teclado

        try (
                Socket server = new Socket("localhost", 5000);
                DataOutputStream out = new DataOutputStream(server.getOutputStream());
                DataInputStream in = new DataInputStream(server.getInputStream())
                ){

            String opc = "";

            while (true) {

                System.out.println("""
                        ==========================
                        1. Listar Libros
                        2. Buscar Libro por título
                        0. Salir
                        ==========================
                        >
                        """);

                opc = sc.nextLine();

                switch (opc) {

                    case "1" -> {

                        out.writeUTF("listar");

                        String estado = in.readUTF();

                        if (!estado.equals("error")) {

                            int cantidadDeDatosALeer = in.readInt();

                            for (int i = 0; i < cantidadDeDatosALeer; i++) {

                                System.out.println(in.readUTF());

                            }

                        } else {

                            System.out.println(in.readUTF()); // Leer el error

                        }
                    }

                    case "2" -> {

                        System.out.print("Introduce el título del libro: ");
                        String titulo = sc.nextLine();

                        out.writeUTF("buscar");
                        out.writeUTF(titulo);

                        String estado = in.readUTF(); // Leemos si es ok o error

                        if (!estado.equals("error")) {

                            int cantidad = in.readInt(); // Si es ok, leemos el int
                            System.out.println(in.readUTF());
                            System.out.println(in.readUTF());
                            System.out.println(in.readUTF());
                            System.out.println(in.readUTF());

                        } else {

                            System.out.println(in.readUTF()); // Si es error, leemos el motivo

                        }
                    }


                    case "0" -> {
                        out.writeUTF("salir");
                        return;
                    }

                }


            }

        } catch (IOException e) {

            System.out.println("Error el el cliente: " + e.getMessage());

        }

    }
}
