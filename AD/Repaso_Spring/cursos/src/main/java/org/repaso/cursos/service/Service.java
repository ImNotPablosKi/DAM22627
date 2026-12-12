package org.repaso.cursos.service;

import org.repaso.cursos.model.Asignatura;
import org.repaso.cursos.model.Estudiante;
import org.repaso.cursos.repository.AsignaturaRepository;
import org.repaso.cursos.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
public class Service {

    @Autowired
    AsignaturaRepository asignaturaRepository;

    @Autowired
    EstudianteRepository estudianteRepository;

    @Transactional
    public Estudiante crearEstudiante(String nombre, String email) {

        Estudiante estudiante = Estudiante.builder()
                .nombre(nombre)
                .email(email)
                .build();

        return estudianteRepository.save(estudiante);

    }

    @Transactional
    public Asignatura crearAsignatura(String titulo) {

        Asignatura asignatura = Asignatura.builder()
                .titulo(titulo).build();

        return asignaturaRepository.save(asignatura);

    }

    @Transactional
    public void matricular(Long idEstudiante, Long idAsignatura) {

        Estudiante estudiante = estudianteRepository.findById(idEstudiante).orElseThrow(
                () -> new IllegalArgumentException("El estudiante a matricular NO existe!!")
        );

        Asignatura asignatura = asignaturaRepository.findById(idAsignatura).orElseThrow(
                () -> new IllegalArgumentException("Esa asignatura NO existe!!")
        );

        estudiante.matricular(asignatura);
        estudianteRepository.save(estudiante);

    }

    @Transactional
    public void desmatricular(Long idEstudiante, Long idAsignatura) {

        Estudiante estudiante = estudianteRepository.findById(idEstudiante).orElseThrow(
                () -> new IllegalArgumentException("El estudiante a des-matricular NO existe!!")
        );

        Asignatura asignatura = asignaturaRepository.findById(idAsignatura).orElseThrow(
                () -> new IllegalArgumentException("Esa asignatura NO existe!!")
        );

        estudiante.desmatricular(asignatura);
        estudianteRepository.save(estudiante);

    }

    // Consultas varias
    @Transactional(readOnly = true)
    public List<Estudiante> listarEstudiantes() {

        return estudianteRepository.findAll();

    }

    @Transactional(readOnly = true)
    public List<Asignatura> listarAsignaturas() {

        return asignaturaRepository.findAll();

    }

    @Transactional
    public void borrarEstudiante(Long idEstudiante) {

        Estudiante estudiante = estudianteRepository.findById(idEstudiante).orElseThrow(
                () -> new IllegalArgumentException("El estudiante que quieres borrar NO existe!!")
        );

        // Al ser el modelo owner, hibernate borra automáticamente sus filas en la tabla intermedia
        estudianteRepository.delete(estudiante);

    }

    @Transactional
    public void borrarAsignatura(Long idAsignatura) {

        Asignatura asignatura = asignaturaRepository.findById(idAsignatura).orElseThrow(
                () -> new IllegalArgumentException("La asignatura que quieres borrar NO existe!!")
        );

        // IMPORTANTE: Como Asignatura es el lado inverso (mappedBy), hay que desvincularla
        // de cada estudiante antes de borrarla para que no explote la clave ajena en la tabla intermedia
        for (Estudiante estudiante: asignatura.getEstudiantes()) {

            estudiante.getAsignaturas().remove(asignatura);

        }

        // Borrar TODOS los estudiantes asignados a la asignatura que queremos borrar
        asignatura.getEstudiantes().clear();

        asignaturaRepository.delete(asignatura);

    }

}
