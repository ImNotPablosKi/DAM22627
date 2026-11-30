package ad.repaso.diseno.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Habitacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    private String nombre;

    @Builder.Default // Para que al usar el builder() no me marque la lista como null si no le paso una
    @OneToMany(mappedBy = "habitacion")
    List<Reserva> reservas = new ArrayList<>();

}
