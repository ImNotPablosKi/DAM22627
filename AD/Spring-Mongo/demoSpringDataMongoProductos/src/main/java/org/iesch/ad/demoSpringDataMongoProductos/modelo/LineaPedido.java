package org.iesch.ad.demoSpringDataMongoProductos.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LineaPedido {

    private String skuProducto;
    private String nombreProducto;
    private Integer cantidad;
    private Double precioUnitario;

    public Double getSubtotal() {

        return cantidad * precioUnitario;

    }

}
