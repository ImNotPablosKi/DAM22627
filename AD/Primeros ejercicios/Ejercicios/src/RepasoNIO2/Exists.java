package RepasoNIO2;

import java.nio.file.Files;
import java.nio.file.Path;

public class Exists {
    static void main() {

        Path ruta = Path.of("Ejercicios/src/StreamsThrowback/products.csv");

        // Comprueba si existe (puede ser archivo o directorio)
        if (Files.exists(ruta)) {
            System.out.println("La ruta existe.");
        }

        // Recomendado: Comprueba que existe Y que es un archivo normal (no una carpeta)
        if (Files.isRegularFile(ruta)) {
            System.out.println("El archivo CSV existe y es válido.");
        } else {
            System.out.println("El archivo no existe o es un directorio.");
        }

    }
}
