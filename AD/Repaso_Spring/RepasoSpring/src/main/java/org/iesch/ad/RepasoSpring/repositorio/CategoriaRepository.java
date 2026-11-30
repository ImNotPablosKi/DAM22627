package org.iesch.ad.RepasoSpring.repositorio;

import org.iesch.ad.RepasoSpring.modelo.Categoria;
import org.iesch.ad.RepasoSpring.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

    

}
