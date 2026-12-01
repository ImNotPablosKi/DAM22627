package Ejercicio2_Ej2;

import Ejercicio2_Ej2.modelo.Contacto;
import Ejercicio2_Ej2.modelo.Peticion;
import Ejercicio2_Ej2.modelo.Respuesta;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class HiloServidor implements Runnable {

    final Socket cliente;
    List<Contacto> contactos;

    public HiloServidor(Socket cliente, List<Contacto> contactos) {
        this.cliente = cliente;
        this.contactos = contactos;
    }

    @Override
    public void run() {

        try (
                Socket socket = this.cliente;
                ObjectOutputStream out = new ObjectOutputStream(cliente.getOutputStream());
                ObjectInputStream in = new ObjectInputStream(cliente.getInputStream())
                ) {

            Peticion peticion;
            Respuesta respuesta = null;

            do {

                peticion = (Peticion) in.readObject();

                switch (peticion.getAccion()) {

                    case LISTAR -> respuesta = new Respuesta(true, "Lista completa: ", this.contactos);

                    case BUSCAR -> {

                        List<Contacto> encontrados = new ArrayList<>();

                        for (Contacto c: contactos) {

                            if (c.getNombre().equalsIgnoreCase(peticion.getNombreABuscar())) {

                                encontrados.add(c);

                            }

                        }

                        if (!encontrados.isEmpty()) {

                            respuesta = new Respuesta(true, "Contacto encontrado", encontrados);

                        } else respuesta = new Respuesta(false, "No existe ningún contacto con ese nombre", encontrados);

                    }

                    case SALIR -> { break; }

                }

                if (respuesta != null) {

                    out.reset();
                    out.writeObject(respuesta);

                }

            } while (peticion.getAccion() != Peticion.Accion.SALIR);

        } catch (IOException | ClassNotFoundException e) {

            System.out.println(e.getMessage());

        }

    }
}
