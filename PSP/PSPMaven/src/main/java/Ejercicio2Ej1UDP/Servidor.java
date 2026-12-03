package Ejercicio2Ej1UDP;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.file.Files;
import java.nio.file.Path;

public class Servidor {
    static DatagramSocket socket;

    static void main(String[] args) {
        try {

            socket = new DatagramSocket(5322);

            if (recibirTexto().equals("CONEXION")) {
                while (true) {
                    enviarTexto(
                            "<==== MENÚ ====>\n" +
                                    "> 1 - Listar imagenes\n" +
                                    "> 2 - Descargar imagen\n" +
                                    "> 0 - Salir"
                    );
                    enviarTexto("T");

                    String op = recibirTexto();

                    if (op.equals("0")) break;

                    switch (op) {
                        case "1":
                            for (Path path : Files.newDirectoryStream(Path.of("src/main/java/Ejercicio2Ej1UDP/imagenesServidor"))) {
                                enviarTexto(path.getFileName().toString());
                            }
                            break;
                        case "2":
                            enviarTexto("¿De que archivo?");
                            enviarTexto("T");

                            String nombre = recibirTexto();

                            Path archivo = Path.of("src/main/java/Ejercicio2Ej1UDP/imagenesServidor/"+nombre);
                            if (Files.exists(archivo)) {
                                enviarTexto("I");
                                enviarImagen(new Imagen(nombre, Files.readAllBytes(archivo)));
                            } else {
                                enviarTexto("El archivo no existe");
                            }

                            break;
                        default:
                            enviarTexto("La opción ["+op+"] es inválida");
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    static void enviarTexto(String texto){
        byte[] bytes = texto.getBytes();
        try {
            DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321);
            socket.send(packet);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String recibirTexto(){
        byte[] bytes = new byte[1024];
        DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
        try {
            socket.receive(packet);
            return new String(packet.getData()).trim();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static void enviarImagen(Imagen imagen){
        try {

            ByteArrayOutputStream out = new ByteArrayOutputStream();
            ObjectOutputStream outo = new ObjectOutputStream(out);
            outo.writeObject(imagen);
            out.close();

            byte[] bytes = out.toByteArray();
            DatagramPacket packet = new DatagramPacket(bytes, bytes.length, InetAddress.getByName("127.0.0.1"), 5321);
            socket.send(packet);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
