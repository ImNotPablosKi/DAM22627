package EstudioTCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.List;
import java.util.Scanner;

public class HiloCliente implements Runnable{

    Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            Scanner in = new Scanner(socket.getInputStream());
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String op = "";
            while (true){
                out.println(
                        "<==== MENU ====>\n"+
                                "> 1 - Sumar\n"+
                                "> 2 - Restar\n"+
                                "> 0 - Salir"
                );
                out.println("0");

                op = in.nextLine();

                if (op.equals("0")) break;

                switch (op){
                    case "1":
                        out.println("+ Construye una lista +");
                        out.println("L");

                        List<Integer> lista = (List<Integer>) ino.readObject();

                        out.println("Resultado: "+lista.stream().mapToInt(a->a).sum());

                        break;
                    case "2":
                        out.println("- Numero 1 -");
                        out.println("0");

                        int num1 = Integer.parseInt(in.nextLine());

                        out.println("- Numero 2 -");
                        out.println("0");

                        int num2 = Integer.parseInt(in.nextLine());

                        out.println("- Resultado ["+(num1-num2)+"] -");

                        break;
                    default:
                        out.println("Opción: ["+op+"] inválida");
                }
            }

            out.println("CERRAR CONEXION");

        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

    }
}
