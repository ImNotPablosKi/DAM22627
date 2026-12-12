package org.repaso.cursos.model;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.aop.target.LazyInitTargetSource;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long Id;

    private String nombre;
    private String email;

    @Builder.Default
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.EAGER)
    @JoinTable(
            name = "estudiantes_asignaturas",
            joinColumns = @JoinColumn(name = "estudiante_id"), // El campo de ESTE modelo
            inverseJoinColumns = @JoinColumn(name = "asignatura_id") // El campo del OTRO modelo (Clave ajena)
    )
    Set<Asignatura> asignaturas = new HashSet<>();

    // Métodos HELPER para mantener ambos lados sincronizados
    public void matricular(Asignatura asignatura) {

        this.asignaturas.add(asignatura);
        asignatura.getEstudiantes().add(this);

    }

    public void desmatricular(Asignatura asignatura) {

        this.asignaturas.remove(asignatura);
        asignatura.getEstudiantes().remove(this);

    }

}
