package Ejercicio3;

import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class HiloCliente implements Runnable {
    Socket socket;

    public HiloCliente(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            Scanner in = new Scanner(socket.getInputStream());
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());

            List<Libro> list = new ArrayList<>(Arrays.asList(
                    new Libro("Pascualadas", "*_Pasc_Yt_*", 2000, "Comedia"),
                    new Libro("El techo", "Reymond", 2015, "Terror"),
                    new Libro("Está nevando", "*_Pasc_Yt_*", 2000, "Comedia"),
                    new Libro("Piña colada", "The Krey", 2000, "Acción")
            ));

            while (true) {
                out.println("<======== MENU =======>\n" +
                        "> 1 - Listar\n" +
                        "> 2 - obtener libro\n" +
                        "> 0 - Salir");
                out.println("0");

                String resp = in.nextLine();

                if (resp.equals("0")) break;

                switch (resp){
                    case "1":
                        for (Libro libro : list) {
                            out.println(libro);
                        }
                        break;
                    case "2":
                        out.println("¿Que libro?");
                        out.println("0");

                        String libro = in.nextLine();

                        List<Libro> resultado = list.stream().filter(a->a.getTitulo().equals(libro)).toList();

                        if (!resultado.isEmpty() && resultado != null) {
                            out.println("L");
                            outo.writeObject(resultado.getFirst());
                        } else {
                            out.println("No hay libros con el titulo ["+libro+"]");
                        }
                        break;
                    default:
                        out.println("Opcion: ["+resp+"] no valida");
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
