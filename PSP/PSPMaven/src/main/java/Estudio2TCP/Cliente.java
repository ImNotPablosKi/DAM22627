package Estudio2TCP;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static void main() {

        try (Socket socket = new Socket(InetAddress.getByName("127.0.0.1"), 5322)){

            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);


            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());
            outo.flush();
            ObjectInputStream ino = new ObjectInputStream(socket.getInputStream());

            Scanner sc = new Scanner(System.in);


            while (true){
                Info info;
                while (true){
                    info = (Info) ino.readObject();

                    System.out.println(info.mensaje);

                    if (!info.getTipo().equals(Estudio2TCP.Info.Tipo.MENSAJE)) break;
                }

                if (info.getTipo().equals(Info.Tipo.DESCONEXION)) break;

                System.out.print("> ");
                out.println(sc.nextLine());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
