package ad.repaso.diseno.estudio.modeloVeterinario;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Propietario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String tfno;

    @OneToMany(mappedBy = "propietario", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Mascota> mascotas = new ArrayList<>();

    private void addMascota(Mascota mascota) {

        this.mascotas.add(mascota);
        mascota.setPropietario(this);

    }

    private void removeMascota(Mascota mascota) {

        this.mascotas.remove(mascota);
        mascota.setPropietario(null);

    }

}
