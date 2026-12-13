package ad.repaso.diseno.estudio.modeloSocial;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contenido;
    private LocalDateTime fechaPublicacion;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "post_etiqueta",
            joinColumns = @JoinColumn(name = "post_id"),
            inverseJoinColumns = @JoinColumn(name = "etiqueta_id")
    )
    private Set<Etiqueta> etiquetas = new HashSet<>();

    // Helpers
    public void addEtiqueta(Etiqueta etiqueta) {

        this.etiquetas.add(etiqueta);
        etiqueta.getPosts().add(this);

    }

    public void removeEtiqueta(Etiqueta etiqueta) {

        this.etiquetas.remove(etiqueta);
        etiqueta.getPosts().remove(this);

    }
}
