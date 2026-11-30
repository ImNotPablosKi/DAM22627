package ad.repaso.diseno.modelo;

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
public class Actor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String nacionalidad;

    @Builder.Default
    @ManyToMany(mappedBy = "actores") // Apunta exactamente al nombre del atributo en Pelicula
    private Set<Pelicula> peliculas = new HashSet<>();
}
