package org.iesch.ad.RepasoSpring.servicio;

import org.springframework.transaction.annotation.Transactional;
import org.iesch.ad.RepasoSpring.modelo.Categoria;
import org.iesch.ad.RepasoSpring.modelo.Libro;
import org.iesch.ad.RepasoSpring.repositorio.CategoriaRepository;
import org.iesch.ad.RepasoSpring.repositorio.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BibliotecaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private LibroRepository libroRepository;

    @Transactional
    public Categoria crearCategoria(String nombre) {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la categoría no puede estar vacío.");
        }

        Categoria categoria = new Categoria();
        categoria.setNombre(nombre.trim());
        return categoriaRepository.save(categoria);
    }

    @Transactional
    public Libro crearLibro(String titulo, String autor, Long categoriaId) {

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la categoría con ID " + categoriaId));

        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setCategoria(categoria);

        categoria.getLibros().add(libro);

        return libroRepository.save(libro);

    }

    @Transactional(readOnly = true)
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Libro> listarLibros(Long categoriaId) {

        if (categoriaId == null) {
            return libroRepository.findAll();
        }

        if (!categoriaRepository.existsById(categoriaId)) {
            throw new IllegalArgumentException("No existe la categoría con ID " + categoriaId);
        }

        return libroRepository.findByCategoriaId(categoriaId);

    }

    @Transactional
    public Libro cambiarCategoria(Long libroId, Long nuevaCategoriaId) {

        Libro libro = libroRepository.findById(libroId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el libro con ID " + libroId));

        Categoria nuevaCategoria = categoriaRepository.findById(nuevaCategoriaId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la categoría con ID " + nuevaCategoriaId));

        if (libro.getCategoria() != null) {
            libro.getCategoria().getLibros().remove(libro);
        }

        libro.setCategoria(nuevaCategoria);

        nuevaCategoria.getLibros().add(libro);

        return libroRepository.save(libro);

    }

    @Transactional
    public void borrarLibro(Long libroId) {

        Libro libro = libroRepository.findById(libroId)
                .orElseThrow(() -> new IllegalArgumentException("No existe el libro con ID " + libroId));

        if (libro.getCategoria() != null) {
            libro.getCategoria().getLibros().remove(libro);
        }

        libroRepository.delete(libro);

    }

    @Transactional
    public void borrarCategoria(Long categoriaId) {

        Categoria categoria = categoriaRepository.findById(categoriaId)
                .orElseThrow(() -> new IllegalArgumentException("No existe la categoría con ID " + categoriaId));

        if (libroRepository.existsByCategoriaId(categoriaId)) {
            throw new IllegalStateException("La categoría todavía tiene libros asociados.");
        }

        categoriaRepository.delete(categoria);
    }
}
