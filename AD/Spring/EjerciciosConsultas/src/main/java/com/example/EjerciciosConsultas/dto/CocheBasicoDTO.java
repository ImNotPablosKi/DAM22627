package com.example.EjerciciosConsultas.dto;

// Usando 'record' de Java (te crea el constructor, los getters y el toString() automáticamente)
public record CocheBasicoDTO(
        String nombreCliente,
        String matricula,
        Double precio
) {}
