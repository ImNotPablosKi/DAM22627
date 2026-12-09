package org.iesch.ad.demoSpringDataMongoProductos;

import org.iesch.ad.demoSpringDataMongoProductos.modelo.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.iesch.ad.demoSpringDataMongoProductos.repositorio.ProductoRepository;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class DemoSpringDataMongoProductosApplication implements CommandLineRunner {

	@Autowired
	ProductoRepository productoRepository;

	public static void main(String[] args) {
		SpringApplication.run(DemoSpringDataMongoProductosApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		System.out.println("==== LIMPIEZA ====");
		productoRepository.deleteAll();

		System.out.println("==== CRUD BÁSICO ====");
		Producto producto1 = Producto.builder().sku("TEC-001")
				.nombre("Teclado Mecánico").categoria("Periféricos")
				.precio(89.99).stock(15).etiquetas(List.of("gaming", "mecanico", "usb"))
				.build();

		Producto producto2 = Producto.builder().sku("MON-001")
				.nombre("Monitor 27' 4K IPS").categoria("Monitores")
				.precio(349.99).stock(8).etiquetas(List.of("4K", "IPS", "oficina"))
				.build();


		Producto producto3 = Producto.builder().sku("RAT-003")
				.nombre("Ratón inalámbrico ergonómico").categoria("Periféricos")
				.precio(49.99).stock(0).etiquetas(List.of("raton", "inalambrico", "ergonomico"))
				.build();

		List<Producto> productoList = productoRepository.saveAll(List.of(producto1, producto2, producto3));

		System.out.println("==== Sacamos de BBDD ====");
		System.out.println("Nº Productos guardados: " + productoRepository.count());
		System.out.println("==== MOSTRAMOS ====");
		System.out.println(productoRepository.findAll());

		// Demostración de la ausencia del dirty checking
		// Nos obliga a guardar!!

		producto1.setPrecio(79.99);

		// Me lo traigo de BBDD
		Optional<Producto> optionalProducto1enBBDD = productoRepository.findById(producto1.getId());
		if (optionalProducto1enBBDD.isPresent()) {

			Producto producto1enBBDD = optionalProducto1enBBDD.get();
			System.out.println("Muestro q el dirty checking no va: (precio no cambió) --> " + producto1enBBDD);
			System.out.println("Actualizo en BBDD");
			productoRepository.save(producto1);

			System.out.println("Confirmamos el cambio");
			Producto productoTrasUpdate = productoRepository.findById(producto1.getId()).orElseThrow(
					() -> new IllegalArgumentException("ERROOOORRR")
			);

			System.out.println("Tras el cambio: " + productoTrasUpdate);

		}

	}
}
