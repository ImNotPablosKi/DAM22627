package ad.repaso.diseno.estudio.modeloGimnasio;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Socio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String dni;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "taquilla_id", unique = true) // Unique para que no puedan haber dos socios compartiendo la misma taquilla
    private Taquilla taquilla;

    private void asignarTaquilla(Taquilla taquilla) {

        this.taquilla = taquilla;
        if (taquilla != null) {

            taquilla.setSocio(this);

        }

    }

}
