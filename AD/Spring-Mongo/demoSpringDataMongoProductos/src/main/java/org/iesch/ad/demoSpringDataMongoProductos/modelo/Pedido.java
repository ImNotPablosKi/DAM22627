package org.iesch.ad.demoSpringDataMongoProductos.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String Id;

    private String codigoPedido;
    private String clienteEmail;
    private LocalDateTime fecha;
    private String estado; // PENDIENTE, ENVIADO, ENTREGADO

    // Subdocumento Embebido (1:1) SOLO MONGO!!
    private Direccion direccionEnvio;

    // Lista de subdocumentos embebidos (1:N)
    @Builder.Default
    private List<LineaPedido> lineas = new ArrayList<>();

}
