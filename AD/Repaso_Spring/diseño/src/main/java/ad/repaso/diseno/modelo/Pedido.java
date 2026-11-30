package ad.repaso.diseno.modelo;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String nombre;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "direccion_envio_id", nullable = false, unique = true)
    DireccionEnvio direccionEnvio;

}
