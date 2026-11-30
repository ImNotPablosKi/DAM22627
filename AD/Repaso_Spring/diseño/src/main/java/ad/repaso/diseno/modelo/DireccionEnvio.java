package ad.repaso.diseno.modelo;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class DireccionEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    String calle;
    String ciudad;
    String codigoPostal;
    String pais;


    @OneToOne(mappedBy = "direccionEnvio")
    Pedido pedido;

}
