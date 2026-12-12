package org.repaso.cursos.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Asignatura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long Id;

    private String titulo;

    @Builder.Default
    @ManyToMany(mappedBy = "asignaturas", fetch = FetchType.EAGER) // Aquí se mapea por el campo JAVA del otro modelo, no un campo de la BBDD
    Set<Estudiante> estudiantes = new HashSet<>();

}
