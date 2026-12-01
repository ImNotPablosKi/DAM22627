package Ejercicio2_Ej2;

import Ejercicio2_Ej2.modelo.Contacto;
import Ejercicio2_Ej2.modelo.Peticion;
import Ejercicio2_Ej2.modelo.Respuesta;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    static void main() {

        // Scanner propio para meter datos por teclado
        Scanner sc = new Scanner(System.in);

        try (
                Socket server = new Socket("localhost", 5000);
                ObjectOutputStream out = new ObjectOutputStream(server.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(server.getInputStream());
                ) {

            boolean salir = false;

            while (!salir) {

                System.out.println("""
                        ====== OPCIONES ======
                        1. Listar contactos
                        2. Buscar contactos
                        3. Salir
                        ======================
                        >
                        """);

                String op = sc.nextLine();
                Peticion peticion = null;

                switch (op) {

                    case "1":

                        peticion = new Peticion(Peticion.Accion.LISTAR);

                        break;
                    case "2":

                        System.out.println("Introduce el nombre que quieres buscar: \n>");
                        String nombre = sc.nextLine();

                        peticion = new Peticion(Peticion.Accion.BUSCAR, nombre);

                        break;
                    case "3":

                        peticion = new Peticion(Peticion.Accion.SALIR);
                        salir = true;

                        break;
                    default:

                        System.out.println("Opción NO válida!!");
                        continue; // Para volver al principio del while y volver a iterar sin enviar nada al servidor

                }

                out.reset(); // Limpiar el búfer
                out.writeObject(peticion);

                // Si NO HEMOS SALIDO, leer lo que recibimos e imrimir la respuesta
                if (!salir) {

                    Respuesta respuesta = (Respuesta) in.readObject();

                    System.out.println(" ==== " + respuesta.getMensaje() + " ==== ");
                    if (respuesta.isExito()) {

                        for (Contacto c: respuesta.getContactos()) {

                            System.out.println(c);

                        }

                    }
                    System.out.println();

                }

            }

            System.out.println("Desconectado del servidor!");
        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error al ejecutar el cliente: " + e.getMessage());

        }

    }
}
