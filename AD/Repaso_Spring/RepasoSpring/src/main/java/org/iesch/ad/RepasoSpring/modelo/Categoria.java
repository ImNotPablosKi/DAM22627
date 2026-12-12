package org.iesch.ad.RepasoSpring.modelo;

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
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    String nombre;

    // Sin CascadeType.REMOVE para proteger los libros al borrar la categoría
    @OneToMany(mappedBy = "categoria", cascade = {CascadeType.PERSIST})
    private List<Libro> libros = new ArrayList<>(); // "Una categoria puede tener muchos libros"
}
