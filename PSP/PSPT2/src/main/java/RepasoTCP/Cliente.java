package RepasoTCP;

import RepasoTCP.modelo.Pedido;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;

public class Cliente {
    static void main() {

        Scanner sc = new Scanner(System.in);

        try (
                Socket server = new Socket("localhost", 5000);
                ObjectOutputStream out = new ObjectOutputStream(server.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(server.getInputStream())
                ) {

            String opc = "";

            while (!opc.equals("0")) {

                System.out.println("""
                        <><><><><><><><><><><>
                        1. Listar Pedidos
                        2. Buscar un Pedido
                        0. Salir
                        <><><><><><><><><><><>
                        """);

                opc = sc.nextLine();

                switch (opc) {

                    case "1" -> {

                        listar(out, in);

                    }

                    case "2" -> {

                        buscar(out, in);

                    }


                    case "0" -> {

                    }

                    default -> {

                        System.out.println("Opción NO válida!!");
                        continue;

                    }

                }

            }

        } catch (IOException e) {

            System.out.println("Error en el cliente: " + e.getMessage());

        }

    }

    static void listar(ObjectOutputStream out, ObjectInputStream in) {

        try {

            out.writeUTF("listar");
            out.flush();

            if (in.readUTF().equals("error")) {

                System.out.println(in.readUTF());

            } else {

                List<Pedido> pedidos = (List<Pedido>) in.readObject();
                for (Pedido p: pedidos) {

                    System.out.println(p);

                }

            }

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(e.getMessage());

        }

    }

    static void buscar(ObjectOutputStream out, ObjectInputStream in) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Qué producto? \n>");
        String nombre = sc.nextLine();

        try {

            out.writeUTF("buscar");
            out.writeUTF(nombre);
            out.flush();

            if (in.readUTF().equals("error")) {

                System.out.println(in.readUTF());

            } else {

                Pedido pedido = (Pedido) in.readObject();
                System.out.println("Pedido encontrado! - " + pedido);

            }


        } catch (IOException | ClassNotFoundException e) {

            System.out.println(e.getMessage());

        }

    }
}
