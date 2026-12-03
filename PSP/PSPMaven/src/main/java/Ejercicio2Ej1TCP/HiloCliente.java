package Ejercicio2Ej1TCP;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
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
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            ObjectOutputStream outo = new ObjectOutputStream(socket.getOutputStream());

            while (true){
                out.println(
                        "<==== MENÚ ====>\n"+
                                "> 1 - Listar imagenes\n"+
                                "> 2 - Descargar imagen\n"+
                                "> 0 - Salir"
                );
                out.println("T");

                String op = in.nextLine();

                if (op.equals("0")) break;

                switch (op){
                    case "1":

                        out.println();
                        Files.newDirectoryStream(Path.of("src/main/java/Ejercicio2Ej1TCP/imagenesServidor")).forEach(a->{
                            out.println(a.getFileName());
                        });
                        out.println();

                        break;
                    case "2":

                        out.println("¿Que imagen?");
                        out.println("T");

                        String nombre = in.nextLine();

                        Path path = Path.of("src/main/java/Ejercicio2Ej1TCP/imagenesServidor/" + nombre);
                        if (Files.exists(path)) {

                            out.println("I");
                            outo.writeObject(new Imagen(nombre, Files.readAllBytes(path)));

                        } else {
                            out.println("El archivo ["+nombre+"] no existe");
                        }

                        break;
                    default:
                        out.println("Opción: ["+op+"] inválida");
                        break;
                }

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
