package EstudioTCP;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cliente {

    public static void main(String[] args) {

        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            while (true){
                String resp="";
                while (!resp.equals("0") && !resp.equals("CERRAR CONEXION") && !resp.equals("L")) {
                    resp = in.nextLine();
                    if (!resp.equals("0") && !resp.equals("L")) System.out.println(resp);
                }

                if (resp.equals("CERRAR CONEXION")) break;

                if (resp.equals("L")) {
                    List<Integer> lista = new ArrayList<>();
                    do {
                        try {
                            System.out.print("+ ");
                            if (!sc.hasNextInt()) break;
                            String num = sc.nextLine();

                            if (!num.isEmpty()) {
                                lista.add(Integer.parseInt(num));
                            }

                        } catch (NumberFormatException e) {
                            throw new RuntimeException(e);
                        }
                    }while (true);

                    System.out.println("Lista: "+lista);
                    outo.writeObject(lista);

                    sc.nextLine();
                } else {
                    System.out.print("> ");
                    out.println(sc.nextLine());
                }
            }


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
