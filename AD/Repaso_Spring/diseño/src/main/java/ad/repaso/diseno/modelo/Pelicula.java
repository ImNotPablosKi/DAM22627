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
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private Integer anioEstreno;

    @Builder.Default // Necesario para que Lombok no deje el Set en null al usar .builder()
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "pelis_actores",
            joinColumns = @JoinColumn(name = "pelicula_id"), // MI CAMPO
            inverseJoinColumns = @JoinColumn(name = "actor_id") // EL CAMPO DEL OTRO
    )
    private Set<Actor> actores = new HashSet<>();

    // Método auxiliar (Helper) para mantener ambos lados sincronizados en Java
    public void addActor(Actor actor) {

        this.actores.add(actor);
        actor.getPeliculas().add(this);

    }

    public void removeActor(Actor actor) {

        this.actores.remove(actor);
        actor.getPeliculas().remove(this);

    }
}
