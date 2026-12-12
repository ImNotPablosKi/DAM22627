package org.repaso.cursos.repository;

import org.repaso.cursos.model.Asignatura;
import org.repaso.cursos.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsignaturaRepository extends JpaRepository<Asignatura, Long> {

    List<Asignatura> findByEstudiantesId(Long estudianteId);

}
