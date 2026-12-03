package Estudio2TCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClienteHilo implements Runnable {
    Socket socket;

    public ClienteHilo(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());
            outo.flush();
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());

            while (true){

                outo.writeObject(new Info("1 - Saludar\n2 - Sumar\n0 - Salir", Info.Tipo.FIN_MENSAJE));
                outo.flush();

                String op = in.nextLine();

                switch (op) {
                    case "1":
                        outo.writeObject(new Info("ola 👋", Info.Tipo.MENSAJE));
                        outo.flush();
                        break;
                    case "2":
                        outo.writeObject(new Info("Dame numeros", Info.Tipo.FIN_MENSAJE));
                        outo.flush();
                        List<Integer> nums = new ArrayList<>();
                        while (true) {
                            String num = in.nextLine();
                            try {
                                nums.add(Integer.parseInt(num));
                            } catch (NumberFormatException e) {
                                break;
                            }
                            outo.writeObject(new Info("Lista: " + nums, Info.Tipo.FIN_MENSAJE));
                            outo.flush();
                        }
                        outo.writeObject(new Info("Resultado: "+nums.stream().mapToInt(a -> a).sum(), Info.Tipo.MENSAJE));
                        outo.flush();
                        break;
                    case "0":
                        outo.writeObject(new Info("Se acabó", Info.Tipo.DESCONEXION));
                        outo.flush();
                        break;
                    default:
                        outo.writeObject(new Info("Opción inválida", Info.Tipo.MENSAJE));
                        outo.flush();
                }

                if (op.equals("0")) break;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
