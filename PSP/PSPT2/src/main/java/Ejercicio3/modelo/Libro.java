package Ejercicio3.modelo;

import java.io.Serializable;

public class Libro implements Serializable {

    private String titulo;
    private String autor;
    private int anio;
    private String categoria;

    public Libro(String titulo, String autor, int anio, String categoria) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.categoria = categoria;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public String getCategoria() {
        return categoria;
    }
}
