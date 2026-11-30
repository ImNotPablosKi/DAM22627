package StreamsThrowback;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class StreamsProductos {
    static void main() {

        List<Producto> productos = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(Path.of("Ejercicios/src/StreamsThrowback/products.csv"))){

            br.readLine(); // Saltar la primera linea pq es la cabecera

            String line;

            while ((line = br.readLine()) != null) {

                String[] dato = line.split(",");

                Producto producto = new Producto(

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

                );

                productos.add(producto);

            }

            System.out.println("==== Ejercicios Streams ==== \n");

            System.out.println("==== EJ1 ====");
            productos.forEach(System.out::println);

            System.out.println("==== EJ2 ====");
            productos.stream().map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ3 ====");
            productos.stream().filter(p -> p.getUnitsInStock() < 10).map(p -> p.getProductName()).forEach(System.out::println);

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
                    .sorted(Comparator.comparing(Producto::getUnitsInStock)
                            .thenComparing(Comparator.comparing(Producto::getProductName, Comparator.reverseOrder())))
                    .map(p -> p.getProductName()).forEach(System.out::println);

            System.out.println("==== EJ7 ====");
            productos.stream().filter(p -> p.getUnitsInStock() > 10)
                    .sorted(Comparator.comparing(Producto::getUnitsInStock, Comparator.reverseOrder())
                            .thenComparing(Producto::getProductName)).map(p -> p.getProductName())
                    .forEach(System.out::println);

            System.out.println("==== EJ8 ====");
            Map<Integer, Long> productosPorProveedor = productos.stream()
                    .collect(Collectors.groupingBy(Producto::getSupplierId, Collectors.counting()));

            productosPorProveedor.forEach((proveedor, cantidad) -> System.out.println("Proveedor: " + proveedor + ", cantidad: " + cantidad));

            System.out.println("==== EJ9 ====");
            productos.stream()
                    .collect(Collectors.groupingBy(Producto::getUnitsInStock, Collectors.summingDouble(Producto::getUnitPrice)))
                    .entrySet().stream()
                    .filter(e -> e.getValue() > 100)
                    .forEach(e -> System.out.println("Unidades en stock: " + e.getKey() + " | Precio: " + e.getValue()));

            System.out.println("==== EJ10 ====");
            System.out.println("Promedio de productos: " +
                    productos.stream().collect(
                            Collectors.averagingInt(Producto::getUnitsInStock)
                    )
            );

            System.out.println("==== EJ11 ====");
            Optional<Producto> masCaro = productos.stream().max(Comparator.comparingDouble(Producto::getUnitPrice));
            masCaro.ifPresent(p -> System.out.println(p.getProductName() + ", Precio: " + p.getUnitPrice()));

            System.out.println("==== EJ12 ====");
            productos.stream().limit(50).forEach(System.out::println);

        } catch (IOException e) {

            System.out.println("Error al leer el archivo");

        }

    }
}
