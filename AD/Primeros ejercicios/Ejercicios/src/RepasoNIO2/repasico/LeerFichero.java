package RepasoNIO2.repasico;

import StreamsThrowback.Producto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class LeerFichero {
    static void main() {

        // Lista principal para almacenar elementos
        List<Producto> productos = new ArrayList<>();

        // Stream de todas las lineas que recoja el Files.lines de x archivo como path
        try (Stream<String> lines = Files.lines(Path.of("Ejercicios/src/StreamsThrowback/products.csv"))){

            // Rellenar la lista con datos, saltar la cabecera y splittear por comas, una vez hecho eso
            // se mapea cada linea como dato para crear uin nuevo elemento en la lista
            productos = lines.skip(1).map(line -> line.split(","))
                    .map(dato -> new Producto(
                            Integer.parseInt(dato[0]),
                            dato[1],
                            Integer.parseInt(dato[2]),
                            Integer.parseInt(dato[3]),
                            dato[4],
                            Double.parseDouble(dato[5]),
                            Integer.parseInt(dato[6]),
                            Integer.parseInt(dato[7]),
                            Integer.parseInt(dato[8]),
                            Boolean.parseBoolean(dato[9])
                    )).toList(); // Devolver como lista

        } catch (IOException e) {

            System.out.println("bú");

        }

    }
}
