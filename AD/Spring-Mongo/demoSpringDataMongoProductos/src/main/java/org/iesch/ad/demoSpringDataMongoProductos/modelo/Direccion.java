package org.iesch.ad.demoSpringDataMongoProductos.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Direccion {

    private String calle;
    private String ciudad;
    private String codigoPostal;

}
