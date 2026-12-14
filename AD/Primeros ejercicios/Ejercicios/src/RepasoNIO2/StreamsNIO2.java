package RepasoNIO2;

import StreamsThrowback.Producto;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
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

            System.out.println("==== EJ2 ====");
            productos.stream().map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ3 ====");
            productos.stream().filter(p -> p.getUnitsInStock() < 10)
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ4 ====");
            productos.stream().filter(p -> p.getUnitsInStock() < 10)
                    .sorted(Comparator.comparing(Producto::getUnitsInStock))
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ5 ====");
            productos.stream().filter(p -> p.getUnitsInStock() < 10)
                    .sorted(Comparator.comparing(Producto::getUnitsInStock).reversed())
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ6 ====");
            productos.stream().filter(p -> p.getUnitsInStock() > 10)
                    .sorted(Comparator.comparing(Producto::getUnitsInStock).reversed().thenComparing((Producto::getProductName)))
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ7 ====");
            productos.stream().filter(p -> p.getUnitsInStock() > 10)
                    .sorted(Comparator.comparing(Producto::getUnitsInStock).thenComparing(Producto::getProductName, Comparator.reverseOrder()))
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ8 ====");
            Map<Integer, Long> productosPorProveedor = productos.stream().collect(Collectors.groupingBy(Producto::getSupplierId, Collectors.counting()));
            productosPorProveedor.forEach((k,v) -> System.out.println("Proveedor " + k + ": " + v + " productos"));

            System.out.println("==== EJ9 ====");
            productos.stream()
                    .collect(Collectors.groupingBy(Producto::getUnitsInStock, Collectors.summingDouble(Producto::getUnitPrice)))
                    .entrySet().stream().filter(entry -> entry.getValue() > 100)
                    .forEach(System.out::println);

            System.out.println("==== EJ10 ====");
            System.out.println(productos.stream().mapToInt(Producto::getUnitsInStock).average().orElse(0.0));
//            productos.stream().collect(Collectors.groupingBy(Producto::getProductName, Collectors.averagingDouble(Producto::getUnitsInStock)))
//                    .entrySet().stream()
//                    .forEach(entry -> System.out.println("Producto: " + entry.getKey() + ", Existencias -> " + entry.getValue()));

            System.out.println("==== EJ11 ====");
            productos.stream().max(Comparator.comparing(Producto::getUnitPrice)).ifPresent(System.out::println);

            System.out.println("==== EJ12 ====");
            productos.stream().limit(50).forEach(System.out::println);

        } catch (IOException e) {

            e.printStackTrace();

        }

    }
}
