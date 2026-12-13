package RepasoNIO2;

import StreamsThrowback.Producto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class StreamsNIO2 {
    static void main() {

        List<Producto> productos = new ArrayList<>();

        try (Stream<String> lineas = Files.lines(Path.of("Ejercicios/src/StreamsThrowback/products.csv"))) {

            productos = lineas
                    .skip(1) // Sustituye a br.readLine() para saltar la cabecera
                    .map(line -> line.split(","))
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
                    ))
                    .toList(); // Devuelve la List<Producto> directamente (Java 16+)

            System.out.println("==== EJ1 ====");
            productos.forEach(System.out::println);

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
}
