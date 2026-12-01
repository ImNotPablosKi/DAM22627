package Ejercicio2_Ej2;

import Ejercicio2_Ej2.modelo.Contacto;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class Servidor {

    public static void main(String[] args) {

        List<Contacto> contactos = new ArrayList<>();

        contactos.add(new Contacto("Luis", 666666666, "elinequivoco@chomon.es"));
        contactos.add(new Contacto("Pascual", 676767676, "maestro.taller@chomon.es"));
        contactos.add(new Contacto("Juanma", 689345122, "javadoc.juanma@chomon.es"));

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            while (true) {

                Socket cliente = serverSocket.accept();
                new Thread(new HiloServidor(cliente, contactos)).start();

            }

        } catch (IOException e) {

            System.out.println("Error al conectar con el server: " + e.getMessage());

        }

    }

}
