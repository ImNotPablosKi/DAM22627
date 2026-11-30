package org.iesch.ad.RepasoSpring.repositorio;

import jdk.dynalink.linker.LinkerServices;
import org.iesch.ad.RepasoSpring.modelo.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByCategoriaId(Long id);
    boolean existsByCategoriaId(Long id);

}
