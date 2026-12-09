package org.iesch.ad.demoSpringDataMongoProductos.repositorio;

import org.iesch.ad.demoSpringDataMongoProductos.modelo.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends MongoRepository<Producto, String> {
}