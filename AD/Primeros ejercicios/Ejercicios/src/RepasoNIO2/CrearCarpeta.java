package RepasoNIO2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CrearCarpeta {
    public static void main(String[] args) {

        Path carpeta = Path.of("Ejercicios/src/niggy");

        try {

            // Crea toda la jerarquía de carpetas si no existe, no lanza una excepción si ya existe
            Files.createDirectories(carpeta);
            System.out.println("Carpeta lista en: " + carpeta.toAbsolutePath());

        } catch (IOException e) {

            System.err.println("No se ha podido crear la carpeta: " + e.getMessage());

        }
    }
}
